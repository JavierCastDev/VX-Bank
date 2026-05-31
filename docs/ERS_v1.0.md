# Especificación de Requerimientos de Software (ERS) - VX Bank

**Versión:** 1.0
**Fase:** Producto Mínimo Viable (MVP)

| Editor | Comentarios | Fecha de edición |
| :--- | :--- | :--- |
| Javier Castillo | Establecimiento de ERS inicial para el MVP de VX Bank. | 30 de mayo de 2026 |

---

### 1. Descripción General del Sistema
VX Bank es una plataforma de simulación bancaria diseñada para demostrar capacidades técnicas en el desarrollo de software *Full-Stack* y móvil. La versión 1.0 se centrará exclusivamente en la gestión de cuentas de débito transaccionales, permitiendo a los usuarios registrarse, gestionar sus fondos simulados y realizar transferencias internas.

### 2. Requerimientos Funcionales (RF)

Los requerimientos funcionales describen lo que el sistema **debe hacer**.

* **RF01 - Gestión de Identidad (Auth):**
  * El sistema debe permitir el registro de nuevos usuarios mediante correo electrónico y contraseña.
  * El sistema debe permitir el inicio y cierre de sesión (Login/Logout).
  * El sistema debe permitir al usuario modificar su perfil (nombre, teléfono) y eliminar su cuenta de forma definitiva.

* **RF02 - Gestión de Productos Financieros:**
  * Al completar el registro, el sistema debe crear automáticamente una cuenta de débito única asociada al usuario.
  * El sistema debe generar un número de cuenta único (ej. CLABE o número de 10 dígitos) para cada cuenta de débito.

* **RF03 - Simulación de Fondeo (Depósitos):**
  * El sistema debe proveer un mecanismo de "Fondeo de Sandbox" que permita al usuario ingresar un monto arbitrario para sumar a su saldo disponible.

* **RF04 - Motor de Transferencias:**
  * El sistema debe permitir transferencias entre cuentas propias del mismo usuario.
  * El sistema debe permitir transferencias a cuentas de terceros dentro de la plataforma, validando previamente que la cuenta destino exista.
  * El sistema debe validar que el saldo de la cuenta origen sea mayor o igual al monto a transferir antes de procesar la operación.

* **RF05 - Consultas y Movimientos:**
  * El sistema debe mostrar el saldo actual de la cuenta de débito en la pantalla principal (Dashboard).
  * El sistema debe generar un registro (log) inmutable por cada transferencia o fondeo realizado.
  * El sistema debe mostrar un historial de movimientos ordenado del más reciente al más antiguo, paginado en bloques de 10 a 15 registros.

### 3. Requerimientos No Funcionales (RNF)

Los requerimientos no funcionales describen **cómo** debe comportarse el sistema.

* **RNF01 - Seguridad:** Las contraseñas deben estar encriptadas en la base de datos. Las rutas de la API deben estar protegidas mediante un token de autorización (JWT).
* **RNF02 - Integridad Transaccional:** Las transferencias deben ejecutarse bajo un bloque transaccional (ACID). Si falla el depósito al destino, el cargo al origen debe revertirse (*Rollback*).
* **RNF03 - Trazabilidad:** Un registro de transacción (movimiento) no puede ser modificado ni eliminado una vez creado, simulando una auditoría financiera real.