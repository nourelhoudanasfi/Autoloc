package tn.esprit.autoloc.autoloc.web.dto;

import tn.esprit.autoloc.autoloc.domain.RoleEmploye;

public record EmployeRequest(String nom, String prenom, RoleEmploye role) { }