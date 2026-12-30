package tn.esprit.autoloc.autoloc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autoloc.calcul.*;
import tn.esprit.autoloc.autoloc.domain.*;
import tn.esprit.autoloc.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autoloc.repository.*;
import tn.esprit.autoloc.autoloc.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ServicesTest {

    // ---------------------------------------------------------------- Agence
    @Nested
    @ExtendWith(MockitoExtension.class)
    class AgenceServiceTests {

        @Mock IAgenceRepository repository;
        @Mock IVehiculeService vehiculeService;
        @Mock IEmployeService employeService;
        @InjectMocks AgenceServiceImpl service;

        private Agence agenceValide() {
            return Agence.builder().nom("AutoLoc Tunis Centre").ville("Tunis")
                    .adresse("12 Avenue Habib Bourguiba").telephone("71000000").build();
        }

        @Test
        void createValide() {
            Agence a = agenceValide();
            when(repository.save(a)).thenReturn(a);
            assertSame(a, service.create(a));
        }

        @Test
        void createAvecIdLeveException() {
            Agence a = agenceValide();
            a.setId(5L);
            assertThrows(IllegalArgumentException.class, () -> service.create(a));
            verify(repository, never()).save(any());
        }

        @Test
        void createInvalideLeveException() {
            Agence a = agenceValide();
            a.setNom("");
            assertThrows(IllegalArgumentException.class, () -> service.create(a));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void updateModifieLesChamps() {
            Agence existante = agenceValide();
            Agence source = agenceValide();
            source.setNom("Nouveau nom");
            when(repository.findById(1L)).thenReturn(Optional.of(existante));
            when(repository.save(existante)).thenReturn(existante);
            assertEquals("Nouveau nom", service.update(1L, source).getNom());
        }

        @Test
        void deleteByIdDetacheLesVehicules() {
            Agence a = agenceValide();
            Vehicule v = new Vehicule();
            a.addVehicule(v);
            when(repository.findById(1L)).thenReturn(Optional.of(a));
            when(repository.existsById(1L)).thenReturn(true);
            service.deleteById(1L);
            assertNull(v.getAgence());
            verify(repository).deleteById(1L);
        }

        @Test
        void simulerCalculeLeTotal() {
            Agence a = agenceValide();
            a.setId(13L);
            Vehicule v1 = new Vehicule();
            Vehicule v2 = new Vehicule();
            a.addVehicule(v1);
            a.addVehicule(v2);
            when(vehiculeService.calculTarif(v1, 5, VehiculeOffre.WEEKEND)).thenReturn(100.0);
            when(vehiculeService.calculTarif(v2, 5, VehiculeOffre.WEEKEND)).thenReturn(200.0);
            String rapport = service.simuler(a, 5, VehiculeOffre.WEEKEND);
            assertTrue(rapport.contains("Id : 13"));
            assertTrue(rapport.contains("Total : 300.0"));
        }

        @Test
        void ajouterEmployesInsereEtMetAJourEffectif() {
            Agence existante = agenceValide();
            Agence source = agenceValide();
            Employe e1 = new Employe();
            Employe e2 = new Employe();
            source.getEmployes().add(e1);
            source.getEmployes().add(e2);
            when(repository.findById(13L)).thenReturn(Optional.of(existante));
            when(repository.save(any(Agence.class))).thenAnswer(i -> i.getArgument(0));

            Agence resultat = service.ajouterEmployes(13L, source);

            verify(employeService, times(2)).create(any(Employe.class));
            assertEquals(2, resultat.getEffectif());
            assertSame(existante, e1.getAgence());
        }
    }

    // ---------------------------------------------------------- BasicAgence
    @Nested
    @ExtendWith(MockitoExtension.class)
    class BasicAgenceServiceTests {

        @Mock IAgenceRepository agenceRepository;
        @InjectMocks BasicAgenceServiceImpl service;

        private Agence agenceValide() {
            return Agence.builder().nom("AutoLoc").ville("Tunis")
                    .adresse("12 Avenue Habib Bourguiba").telephone("71000000").build();
        }

        @Test
        void checkAgenceNulle() {
            assertFalse(service.check(null, true));
        }

        @Test
        void createValide() {
            Agence a = agenceValide();
            when(agenceRepository.save(a)).thenReturn(a);
            assertSame(a, service.create(a));
        }

        @Test
        void createAvecIdLeveException() {
            Agence a = agenceValide();
            a.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(a));
        }

        @Test
        void createInvalideLeveException() {
            Agence a = agenceValide();
            a.setNom("");
            assertThrows(IllegalArgumentException.class, () -> service.create(a));
            verify(agenceRepository, never()).save(any());
        }

        @Test
        void findByIdInexistant() {
            when(agenceRepository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void findAll() {
            when(agenceRepository.findAll()).thenReturn(List.of(agenceValide()));
            assertEquals(1, service.findAll().size());
        }

        @Test
        void updateModifieLesChamps() {
            Agence existante = agenceValide();
            Agence source = agenceValide();
            source.setNom("Nouveau nom");
            when(agenceRepository.findById(1L)).thenReturn(Optional.of(existante));
            when(agenceRepository.save(existante)).thenReturn(existante);
            assertEquals("Nouveau nom", service.update(1L, source).getNom());
        }

        @Test
        void updateInvalideLeveException() {
            Agence source = agenceValide();
            source.setVille("");
            when(agenceRepository.findById(1L)).thenReturn(Optional.of(agenceValide()));
            assertThrows(IllegalArgumentException.class, () -> service.update(1L, source));
        }

        @Test
        void deleteByIdExistant() {
            when(agenceRepository.existsById(1L)).thenReturn(true);
            service.deleteById(1L);
            verify(agenceRepository).deleteById(1L);
        }

        @Test
        void deleteByIdInexistant() {
            when(agenceRepository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }

        @Test
        void hasVehicules() {
            Agence a = agenceValide();
            a.addVehicule(new Vehicule());
            when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
            assertTrue(service.hasVehicules(1L));
        }

        @Test
        void ajouterEmployesNonSupporte() {
            Agence agence = agenceValide();
            assertThrows(UnsupportedOperationException.class,
                    () -> service.ajouterEmployes(1L, agence));
        }

        @Test
        void findByAdresse() {
            when(agenceRepository.findByAdresseContainingIgnoreCase("Bourguiba"))
                    .thenReturn(List.of(agenceValide()));
            assertEquals(1, service.findByAdresse("Bourguiba").size());
        }

        @Test
        void findAgencesAvecNbVehicules() {
            when(agenceRepository.findAgencesAvecNbVehicules()).thenReturn(List.of());
            assertTrue(service.findAgencesAvecNbVehicules().isEmpty());
        }

        @Test
        void checkEffectifNeFaitRien() {
            assertDoesNotThrow(() -> service.checkEffectif());
            verifyNoInteractions(agenceRepository);
        }
    }

    // -------------------------------------------------------------- Vehicule
    @Nested
    @ExtendWith(MockitoExtension.class)
    class VehiculeServiceTests {

        @Mock IVehiculeRepository repository;
        @Mock IAgenceRepository agenceRepository;
        @Mock IEquipementRepository equipementRepository;
        VehiculeServiceImpl service;

        @BeforeEach
        void init() {
            Map<String, OffreStrategy> strategies = Map.of(
                    "standard", new StandardStrategy(),
                    "weekend", new WeekendStrategy(),
                    "longueDuree", new LongueDureeStrategy());
            service = new VehiculeServiceImpl(repository, strategies, agenceRepository, equipementRepository);
        }

        private Vehicule vehiculeValide() {
            return Vehicule.builder().immatriculation("123 TUN 4567").marque("Renault")
                    .modele("Clio").categorie(CategorieVehicule.CITADINE)
                    .tarifJournalier(new BigDecimal("100.00")).statut(StatutVehicule.DISPONIBLE).build();
        }

        @Test
        void createValide() {
            Vehicule v = vehiculeValide();
            when(repository.save(v)).thenReturn(v);
            assertSame(v, service.create(v));
        }

        @Test
        void createInvalideLeveException() {
            Vehicule v = vehiculeValide();
            v.setMarque("");
            assertThrows(IllegalArgumentException.class, () -> service.create(v));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void calculTarifSansOffre() {
            assertEquals(500.0, service.calculTarif(vehiculeValide(), 5), 0.01);
        }

        @Test
        void calculTarifStandard() {
            assertEquals(500.0, service.calculTarif(vehiculeValide(), 5, VehiculeOffre.STANDARD), 0.01);
        }

        @Test
        void calculTarifWeekend() {
            assertEquals(400.0, service.calculTarif(vehiculeValide(), 5, VehiculeOffre.WEEKEND), 0.01);
        }

        @Test
        void calculTarifLongueDureeSousLeSeuil() {
            assertEquals(375.0, service.calculTarif(vehiculeValide(), 5, VehiculeOffre.LONGUE_DUREE), 0.01);
        }

        @Test
        void calculTarifLongueDureeAuDessusDuSeuil() {
            // 100 * 0,75 * 40 = 3000, puis -5 % = 2850
            assertEquals(2850.0, service.calculTarif(vehiculeValide(), 40, VehiculeOffre.LONGUE_DUREE), 0.01);
        }

        @Test
        void desaffecte() {
            Vehicule v = vehiculeValide();
            v.setAgence(new Agence());
            when(repository.findById(1L)).thenReturn(Optional.of(v));
            when(repository.save(v)).thenReturn(v);
            assertNull(service.desaffecte(1L).getAgence());
        }

        @Test
        void affecteAgence() {
            Vehicule v = vehiculeValide();
            Agence a = new Agence();
            when(repository.findById(1L)).thenReturn(Optional.of(v));
            when(agenceRepository.findById(13L)).thenReturn(Optional.of(a));
            when(repository.save(v)).thenReturn(v);
            assertSame(a, service.affecte(1L, 13L).getAgence());
        }

        @Test
        void affecteAgenceInexistante() {
            when(repository.findById(1L)).thenReturn(Optional.of(vehiculeValide()));
            when(agenceRepository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(RuntimeException.class, () -> service.affecte(1L, 99L));
        }

        @Test
        void affecteEquipement() {
            Vehicule v = vehiculeValide();
            Equipement e = new Equipement();
            when(repository.findById(1L)).thenReturn(Optional.of(v));
            when(equipementRepository.findById(10L)).thenReturn(Optional.of(e));
            when(repository.save(v)).thenReturn(v);
            assertTrue(service.affecteEquipement(1L, 10L).getEquipements().contains(e));
        }
    }

    // --------------------------------------------------------------- Employe
    @Nested
    @ExtendWith(MockitoExtension.class)
    class EmployeServiceTests {

        @Mock IEmployeRepository repository;
        @InjectMocks EmployeServiceImpl service;

        private Employe employeValide() {
            Employe e = new Employe();
            e.setNom("Ben Ali");
            e.setPrenom("Sami");
            e.setRole(RoleEmploye.AGENT);
            return e;
        }

        @Test
        void createValide() {
            Employe e = employeValide();
            when(repository.save(e)).thenReturn(e);
            assertSame(e, service.create(e));
        }

        @Test
        void createAvecIdLeveException() {
            Employe e = employeValide();
            e.setId(3L);
            assertThrows(IllegalArgumentException.class, () -> service.create(e));
        }

        @Test
        void createNomVideLeveException() {
            Employe e = employeValide();
            e.setNom("");
            assertThrows(IllegalArgumentException.class, () -> service.create(e));
        }

        @Test
        void createSansRoleLeveException() {
            Employe e = employeValide();
            e.setRole(null);
            assertThrows(IllegalArgumentException.class, () -> service.create(e));
        }

        @Test
        void updateModifieLesChamps() {
            Employe existant = employeValide();
            Employe source = employeValide();
            source.setPrenom("Karim");
            when(repository.findById(1L)).thenReturn(Optional.of(existant));
            when(repository.save(existant)).thenReturn(existant);
            assertEquals("Karim", service.update(1L, source).getPrenom());
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }

        @Test
        void deleteByIdExistant() {
            when(repository.existsById(1L)).thenReturn(true);
            service.deleteById(1L);
            verify(repository).deleteById(1L);
        }
    }

    // ---------------------------------------------------------------- Client
    @Nested
    @ExtendWith(MockitoExtension.class)
    class ClientServiceTests {

        @Mock IClientRepository repository;
        @InjectMocks ClientServiceImpl service;

        private Client clientValide() {
            Client c = new Client();
            c.setNom("Ben Salah");
            c.setPrenom("Ahmed");
            c.setEmail("ahmed@mail.tn");
            c.setTelephone("20123456");
            c.setNumPermis("P123456");
            return c;
        }

        @Test
        void createValide() {
            Client c = clientValide();
            when(repository.save(c)).thenReturn(c);
            assertSame(c, service.create(c));
        }

        @Test
        void createAvecIdLeveException() {
            Client c = clientValide();
            c.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(c));
        }

        @Test
        void createEmailVideLeveException() {
            Client c = clientValide();
            c.setEmail("");
            assertThrows(IllegalArgumentException.class, () -> service.create(c));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void updateModifieLesChamps() {
            Client existant = clientValide();
            Client source = clientValide();
            source.setNom("Nouveau");
            when(repository.findById(1L)).thenReturn(Optional.of(existant));
            when(repository.save(existant)).thenReturn(existant);
            assertEquals("Nouveau", service.update(1L, source).getNom());
        }

        @Test
        void deleteByIdExistant() {
            when(repository.existsById(1L)).thenReturn(true);
            service.deleteById(1L);
            verify(repository).deleteById(1L);
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }
    }

    // --------------------------------------------------------------- Contrat
    @Nested
    @ExtendWith(MockitoExtension.class)
    class ContratServiceTests {

        @Mock IContratRepository repository;
        @InjectMocks ContratServiceImpl service;

        private Contrat contratValide() {
            Contrat c = new Contrat();
            c.setDateSignature(LocalDate.of(2026, 11, 1));
            c.setMontantTotal(new BigDecimal("500.00"));
            return c;
        }

        @Test
        void createValide() {
            Contrat c = contratValide();
            when(repository.save(c)).thenReturn(c);
            assertSame(c, service.create(c));
        }

        @Test
        void createAvecIdLeveException() {
            Contrat c = contratValide();
            c.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(c));
        }

        @Test
        void createSansMontantLeveException() {
            Contrat c = contratValide();
            c.setMontantTotal(null);
            assertThrows(IllegalArgumentException.class, () -> service.create(c));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void updateModifieLesChamps() {
            Contrat existant = contratValide();
            Contrat source = contratValide();
            source.setValide(true);
            when(repository.findById(1L)).thenReturn(Optional.of(existant));
            when(repository.save(existant)).thenReturn(existant);
            assertTrue(service.update(1L, source).isValide());
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }
    }

    // ----------------------------------------------------------- Maintenance
    @Nested
    @ExtendWith(MockitoExtension.class)
    class MaintenanceServiceTests {

        @Mock IMaintenanceRepository repository;
        @InjectMocks MaintenanceServiceImpl service;

        private Maintenance maintenanceValide() {
            Maintenance m = new Maintenance();
            m.setDateDebut(LocalDate.of(2026, 11, 1));
            m.setDescription("Vidange");
            return m;
        }

        @Test
        void createValide() {
            Maintenance m = maintenanceValide();
            when(repository.save(m)).thenReturn(m);
            assertSame(m, service.create(m));
        }

        @Test
        void createAvecIdLeveException() {
            Maintenance m = maintenanceValide();
            m.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(m));
        }

        @Test
        void createSansDescriptionLeveException() {
            Maintenance m = maintenanceValide();
            m.setDescription("");
            assertThrows(IllegalArgumentException.class, () -> service.create(m));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void updateModifieLesChamps() {
            Maintenance existante = maintenanceValide();
            Maintenance source = maintenanceValide();
            source.setDescription("Freins");
            when(repository.findById(1L)).thenReturn(Optional.of(existante));
            when(repository.save(existante)).thenReturn(existante);
            assertEquals("Freins", service.update(1L, source).getDescription());
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }
    }

    // ----------------------------------------------------------- Reservation
    @Nested
    @ExtendWith(MockitoExtension.class)
    class ReservationServiceTests {

        @Mock IReservationRepository repository;
        @InjectMocks ReservationServiceImpl service;

        private Reservation reservationValide() {
            Reservation r = new Reservation();
            r.setDateDebut(LocalDate.of(2026, 11, 1));
            r.setDateFin(LocalDate.of(2026, 11, 5));
            r.setStatut(StatutReservation.values()[0]);
            return r;
        }

        @Test
        void createValide() {
            Reservation r = reservationValide();
            when(repository.save(r)).thenReturn(r);
            assertSame(r, service.create(r));
        }

        @Test
        void createAvecIdLeveException() {
            Reservation r = reservationValide();
            r.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(r));
        }

        @Test
        void createDateFinAvantDebutLeveException() {
            Reservation r = reservationValide();
            r.setDateFin(LocalDate.of(2026, 10, 1));
            assertThrows(IllegalArgumentException.class, () -> service.create(r));
        }

        @Test
        void createSansStatutLeveException() {
            Reservation r = reservationValide();
            r.setStatut(null);
            assertThrows(IllegalArgumentException.class, () -> service.create(r));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void updateModifieLesChamps() {
            Reservation existante = reservationValide();
            Reservation source = reservationValide();
            source.setDateFin(LocalDate.of(2026, 11, 10));
            when(repository.findById(1L)).thenReturn(Optional.of(existante));
            when(repository.save(existante)).thenReturn(existante);
            assertEquals(LocalDate.of(2026, 11, 10), service.update(1L, source).getDateFin());
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }
    }

    // --------------------------------------------------------------- Paiement
    @Nested
    @ExtendWith(MockitoExtension.class)
    class PaiementServiceTests {

        @Mock IPaiementRepository repository;
        @InjectMocks PaiementServiceImpl service;

        @Test
        void findByIdExistant() {
            Paiement p = new Paiement();
            when(repository.findById(1L)).thenReturn(Optional.of(p));
            assertSame(p, service.findById(1L));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void findAll() {
            when(repository.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));
            assertEquals(2, service.findAll().size());
        }
    }
    // ------------------------------------------------------------ Equipement
    @Nested
    @ExtendWith(MockitoExtension.class)
    class EquipementServiceTests {

        @Mock IEquipementRepository repository;
        @InjectMocks EquipementServiceImpl service;

        private Equipement equipementValide() {
            Equipement e = new Equipement();
            e.setLibelle("GPS");
            return e;
        }

        @Test
        void createValide() {
            Equipement e = equipementValide();
            when(repository.save(e)).thenReturn(e);
            assertSame(e, service.create(e));
        }

        @Test
        void createAvecIdLeveException() {
            Equipement e = equipementValide();
            e.setId(1L);
            assertThrows(IllegalArgumentException.class, () -> service.create(e));
            verify(repository, never()).save(any());
        }

        @Test
        void createLibelleVideLeveException() {
            Equipement e = equipementValide();
            e.setLibelle("");
            assertThrows(IllegalArgumentException.class, () -> service.create(e));
        }

        @Test
        void findByIdInexistant() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
        }

        @Test
        void findAll() {
            when(repository.findAll()).thenReturn(List.of(equipementValide()));
            assertEquals(1, service.findAll().size());
        }

        @Test
        void updateModifieLeLibelle() {
            Equipement existant = equipementValide();
            Equipement source = equipementValide();
            source.setLibelle("Siège bébé");
            when(repository.findById(1L)).thenReturn(Optional.of(existant));
            when(repository.save(existant)).thenReturn(existant);
            assertEquals("Siège bébé", service.update(1L, source).getLibelle());
        }

        @Test
        void updateInvalideLeveException() {
            Equipement source = equipementValide();
            source.setLibelle("");
            when(repository.findById(1L)).thenReturn(Optional.of(equipementValide()));
            assertThrows(IllegalArgumentException.class, () -> service.update(1L, source));
        }

        @Test
        void deleteByIdExistant() {
            when(repository.existsById(1L)).thenReturn(true);
            service.deleteById(1L);
            verify(repository).deleteById(1L);
        }

        @Test
        void deleteByIdInexistant() {
            when(repository.existsById(99L)).thenReturn(false);
            assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        }

        @Test
        void hasVehicules() {
            Equipement e = equipementValide();
            e.getVehicules().add(new Vehicule());
            when(repository.findById(1L)).thenReturn(Optional.of(e));
            assertTrue(service.hasVehicules(1L));
        }
    }
}