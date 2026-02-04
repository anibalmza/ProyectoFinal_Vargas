# ============================================================
# FLUJO_COMPLETO.FEATURE - Scenarios E2E de busqueda empleado
# ============================================================
#
# CONEXIÓN:
# flujo_compra.feature → Steps → Page Objects → Selenium
# ============================================================

Feature: Flujo completo en OrangeHRM
  Como usuario de OrangeHRM
  Quiero poder administrar informacion
  Para obtener los datos que necesito

  # ============================================================
  # SCENARIO 1: Buscar empleado datos existentes
  # ============================================================
  Scenario: Busqueda exitosa de un empleado
    Given estoy logueado como "Admin"
    And estoy en la pagina dashboard
    When hago click en el boton pim
    And ingreso el nombre empleado "john"
    And hago click en el boton search
    Then deberia ver un mensaje record found

  # ============================================================
  # SCENARIO 2 : Buscar empleado datos No existentes
  # ============================================================
  Scenario: Busqueda fallida de un empleado
    Given estoy logueado como "Admin"
    And estoy en la pagina dashboard
    When hago click en el boton pim
    And ingreso el nombre empleado "*"
    And hago click en el boton search
    Then deberia ver un mensaje no record found

  # ============================================================
  # SCENARIO 3: Logout exitoso
  # ============================================================
  Scenario: Logout exitoso
    Given estoy logueado como "Admin"
    And estoy en la pagina dashboard
    Then hago click en logout
    And deberia estar en la pagina de login

  # ============================================================
  # SCENARIO 4: Flujo completo E2E
  # ============================================================
  Scenario: Flujo completo E2E
    Given estoy logueado como "Admin"
    And estoy en la pagina dashboard
    When hago click en el boton pim
    And ingreso el nombre empleado "john"
    And hago click en el boton search
    Then hago click en logout
    And deberia estar en la pagina de login