

# Impact Faible
*  Remove the 'ApiResponses' wrapper from this annotation group [java:S1710]
*  Remove this unused import 'com.fasterxml.jackson.annotation.JsonProperty'. [java:S1128]
*  Use isEmpty() to check whether the collection is empty or not. [java:S1155]
*  Replace this if-then-else statement by a single return statement. [java:S1126]
*  Rename this generic name to match the regular expression '^[A-Z][0-9]?$'. [java:S119]
*  Rename this bean to match the regular expression '^[a-z][a-zA-Z0-9]*$'. [java:S6830]
*  Add a private constructor to hide the implicit public one. [java:S1118]

# Impact Moyen
 * Replace this use of System.out by a logger. [java:S106]
 * Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method. [java:S8688]
 * Add at least one assertion to this test case. [java:S2699]

# Impact Important
* Revoke and change this secret, as it is compromised. [java:S6437]
* Replace this persistent entity with a simple POJO or DTO object. [java:S4684]
*  Make sure this database password gets changed and removed from the code. [secrets:S6703]


