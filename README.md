# AuthUIWorkshop

Proyecto Android de ejemplo para demonstrar interfaz de autenticación usando Material Components.

Fixes incluidos en este commit:
- Ajustes del tema para usar MaterialComponents y evitar crashes al inflar widgets Material.
- Corrección de drawable de fondo `bg_auth_gradient.xml`.
- Reemplazo de estilos `Widget.Material3.*` por `Widget.MaterialComponents.*` en `activity_main.xml`.

Cómo probar:

```bash
# compilar
./gradlew assembleDebug
# instalar en dispositivo/emulador
./gradlew installDebug
# lanzar
adb shell am start -n com.sulbaranjc.authuiworkshop/.MainActivity
```

Si encuentras crashes al inflar Material widgets, revisa que tu tema sea `Theme.MaterialComponents` y que la dependencia `com.google.android.material:material` esté presente.

