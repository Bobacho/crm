import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import java.time.LocalDateTime

def mapper = new ObjectMapper();

def permisos = mapper.createArrayNode();

def Usuario = usuarioService.getClass()
                .getClassLoader()
                .loadClass("com.example.crm.models.Usuario")
                .getDeclaredConstructor()

def Organizacion = organizacionService.getClass()
                    .getClassLoader()
                    .loadClass("com.example.crm.models.Organizacion")
                    .getDeclaredConstructor()


def organizacion1 = Organizacion.newInstance()

organizacion1.setNombre("Luana");

organizacionService.add(organizacion1);

def usuario1 = Usuario.newInstance()

usuario1.setNombreUsuario("admin");
usuario1.setPassword("admin123");

permisos.add("DUMMY")

usuario1.setPermisos(permisos);

usuario1.setOrganizacion(organizacion1);

usuarioService.saveAsync(usuario1).get();

def Metadatos = metadatosService.getClass().getClassLoader()
                  .loadClass("com.example.crm.models.Metadatos")
                  .getDeclaredConstructor()

def metadatos1 = Metadatos.newInstance()

metadatos1.setNombre("Ventas");
metadatos1.setCatalogo("Ventas");
metadatos1.setPermisos(permisos);
metadatos1.setFechaCreacion(LocalDateTime.now());
metadatos1.setOrganizacion(organizacion1);

metadatosService.add(metadatos1).get();

"Datos Finalizados"
