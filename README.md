# conversor-monedas
# 💱 Conversor de Monedas

Aplicación de consola en Java que convierte monedas en tiempo real usando una API de tasas de cambio.

---

## 📖 ¿Qué hace?

Este programa te permite convertir dinero entre diferentes monedas del mundo. Por ejemplo, puedes saber cuántos soles peruanos son 100 dólares, o cuántos yenes japoneses equivalen a 50 euros.

---

## ✨ Funcionalidades

### Conversiones rápidas
- USD ↔ PEN (Dólar ↔ Sol peruano)
- USD ↔ ARS (Dólar ↔ Peso argentino)
- USD ↔ BRL (Dólar ↔ Real brasileño)

### Conversiones personalizadas
Puedes convertir entre estas 10 monedas:
- 🇵🇪 PEN - Sol peruano
- 🇺🇸 USD - Dólar estadounidense
- 🇪🇺 EUR - Euro
- 🇬🇧 GBP - Libra esterlina
- 🇦🇷 ARS - Peso argentino
- 🇧🇷 BRL - Real brasileño
- 🇲🇽 MXN - Peso mexicano
- 🇯🇵 JPY - Yen japonés
- 🇨🇱 CLP - Peso chileno
- 🇨🇴 COP - Peso colombiano

---

## 🚀 Cómo usar

1. **Ejecuta el programa**
2. **Elige una opción del menú**
    - Opciones 1-6: Conversiones rápidas predefinidas
    - Opción 7: Ingresa tus propios códigos de moneda
    - Opción 8: Salir
3. **Ingresa el monto** que quieres convertir
4. **¡Listo!** El programa te mostrará el resultado

### Ejemplo

=== CONVERSOR DE MONEDAS ===

USD a PEN
...
Selecciona: 1
Ingresa el monto: 100

100.0 USD = 376.50 PEN

---

## 🛠️ Requisitos

- Java 17 o superior
- Conexión a Internet
- Biblioteca Gson (para leer JSON)

---

## 📁 Estructura

src/
├── Main.java # Inicia el programa
├── modelos/
│ ├── MenuPrincipal.java # Menú principal
│ ├── MenuSecundario.java # Conversiones personalizadas
│ └── MenuConversor.java # Muestra resultados
└── servicios/
└── ConversorMoneda.java # Conecta con la API

---

## 📝 Notas

- El programa valida que ingreses números correctos
- No acepta montos negativos o vacíos
- Las tasas de cambio se actualizan en tiempo real desde la API

---