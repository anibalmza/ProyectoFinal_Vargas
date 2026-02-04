#==========================================================
# LOGIN.FEATURE - Scenarios de autenticación
#==========================================================
#
# CONEXIÓN:
# login.feature → LoginSteps.java → LoginPage.java → Selenium
#==========================================================

Feature: Login de usuarios en OrangeHRM
  Como usuario de OrangeHRM
  Quiero pode iniciar sesion con mis credenciales
  Para acceder al sistema de administracion RRHH

  # ============================================================
  # SCENARIO 1: Login exitoso (camino feliz)
  # ============================================================
  Scenario: Login exitoso con credenciales validas
    Given estoy en la pagina de login de OrangeHRM
    When ingreso el usuario "Admin"
    And ingreso la contraseña "admin123"
    And hago click en el boton login
    Then deberia estar en la pagina de dashboard
    And el titulo deberia ser "Dashboard"

  # ============================================================
  # SCENARIO 2: Login fallido usuario incorrecto
  # ============================================================
  Scenario: Login fallido con usuario incorrecto
    Given estoy en la pagina de login de OrangeHRM
    When ingreso el usuario "usuario_incorrecto"
    And ingreso la contraseña "password_incorrecto"
    And hago click en el boton login
    Then deberia ver el mensaje "Invalid credentials"
    And deberia permanecer en la pagina de login

  # ============================================================
  # SCENARIO 3: Login fallido - contraseña incorrecta
  # ============================================================
  Scenario: Login fallido con contraseña incorrecta
    Given estoy en la pagina de login de OrangeHRM
    When ingreso el usuario "Admin"
    And ingreso la contraseña "password_incorrecto"
    And hago click en el boton login
    Then deberia ver el mensaje "Invalid credentials"
    And deberia permanecer en la pagina de login

  # ============================================================
  # SCENARIO 4: Login fallido - campos vacíos
  # ============================================================
  Scenario: Login fallido campos vacios
    Given estoy en la pagina de login de OrangeHRM
    When ingreso el usuario ""
    And ingreso la contraseña ""
    And hago click en el boton login
    Then deberia ver un mensaje de error de campo
    And deberia permanecer en la pagina de login

  # ============================================================
  # SCENARIO 5: Login fallido - solo usuario
  # ============================================================
  Scenario: Login fallido solo usuario
    Given estoy en la pagina de login de OrangeHRM
    When ingreso el usuario "Admin"
    And ingreso la contraseña ""
    And hago click en el boton login
    Then deberia ver un mensaje de error de campo
    And deberia permanecer en la pagina de login