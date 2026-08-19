# language: es

@perfil
Característica: Cierre de sesión seguro

  Escenario: Cerrar sesión regresa al login y no permite volver al dashboard
    Dado que Jaime inició sesión para gestionar su perfil con el usuario "jaime"
    Y abre la pantalla de perfil
    Cuando cierra la sesión
    Entonces debería regresar a la pantalla de login
    Cuando presiona el botón atrás del sistema
    Entonces no debería volver al dashboard