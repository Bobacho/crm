import java.lang.Math;
import java.time.LocalDateTime;
import java.nio.file.Path;
import java.util.stream.Collectors;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;
import tools.jackson.core.JsonParser;



debugs = []



Organizacion = organizacionService.getClass()
                    .getClassLoader()
                    .loadClass("com.example.crm.models.Organizacion")
                    .getDeclaredConstructor()

UsuarioDto = usuarioService.getClass()
                .getClassLoader()
                .loadClass("com.example.crm.dto.UsuarioDto")
                .getDeclaredConstructor()

Usuario = usuarioService.getClass()
                .getClassLoader()
                .loadClass("com.example.crm.models.Usuario")
                .getDeclaredConstructor()

Metadato = metadatosService.getClass()
                .getClassLoader()
                .loadClass("com.example.crm.models.Metadatos")
                .getDeclaredConstructor()

Columna = columnaService.getClass()
                .getClassLoader()
                .loadClass("com.example.crm.models.Columna")
                .getDeclaredConstructor()

def generateOrganizacionDummy(){
  try{
  nombresOrganizacion = [];
  mapper = new ObjectMapper();
  organizacionesJson = mapper.readTree(Path.of("./scripts/data/organizaciones.json"));
  start = System.currentTimeMillis();
  for(organizacionJson in organizacionesJson){
    organizacion = Organizacion.newInstance();
    organizacion.setNombre(organizacionJson.get("nombre").asString());
    organizacionService.add(organizacion);
  }
  debugs.add((System.currentTimeMillis() - start).toString() + "ms transcurridos");
  return "Organizaciones generadas"
  }
  catch(Exception e){
    String stackTrace = Arrays.stream(e.getStackTrace())
                          .map(StackTraceElement::toString)
                          .collect(Collectors.joining(System.getProperty("line.separator")));
    return [e.toString(),stackTrace];
  }
}
debugs.add(generateOrganizacionDummy())

def generateUsuarioDummy(){
  try{
    mapper = new ObjectMapper();
    usuariosJson = mapper.readTree(Path.of("./scripts/data/usuarios.json"))
    start = System.currentTimeMillis();
    BATCH_SIZE = 1
    chunk = organizacionService.getSize() / BATCH_SIZE;
    current = 1
    counter = 1
    //for(int j=0;j<BATCH_SIZE;j++){
      for(usuarioJson in usuariosJson){
        usuarios = [];
        for(int i=current;/*i<=current+chunk && i<organizacionService.getSize()*/ i < 20;i++){
          usuario = Usuario.newInstance();
          usuario.setNombreUsuario(usuarioJson.get("nombreUsuario").asString());
          usuario.setPassword(usuarioJson.get("password").asString())
          array = mapper.createArrayNode();
          array.add("VER_ORGANIZACION");
          usuario.setPermisos(array);
          organizacion = Organizacion.newInstance()
          organizacion.setId(i)
          usuario.setOrganizacion(organizacion)
          usuarios.add(usuario)
          counter ++
        }
        usuarioService.saveSyncAll(usuarios);
      }
      current += chunk;
      println("${j} CHUNK + ${counter} usuarios")
      println("${counter} COUNTER")
    //}
    debugs.add((System.currentTimeMillis() - start).toString() + "ms transcurridos");
    debugs.add("Usuarios generados")
  }
  catch(Exception e){
    String stackTrace = Arrays.stream(e.getStackTrace())
                          .map(StackTraceElement::toString)
                          .collect(Collectors.joining(System.getProperty("line.separator")));
    return [e.toString(),stackTrace];
  }
}
generateUsuarioDummy()
//debugs.add(generateUsuarioDummy())

def generateMetadatosDummy(){
  try{
    mapper = new ObjectMapper()
    metadatosJson = mapper.readTree(Path.of("./scripts/data/metadatos.json"))
    println(metadatosJson)
    for(metadatoJson in metadatosJson){
      metadato = Metadato.newInstance()
      metadato.setNombre(metadatoJson.get("nombre").asString())
      metadato.setCatalogo(metadatoJson.get("catalogo").asString())
      metadato.setFechaCreacion(LocalDateTime.now());

      array = mapper.createArrayNode();
      array.add("VER_ORGANIZACION")
      metadato.setPermisos(array);
      
      organizacion = Organizacion.newInstance()
      for(int i=1;i<=10;i++){
        organizacion.setId(i);
        metadato.setOrganizacion(organizacion)
        metadatosService.add(metadato);
      }
    }
    debugs.add("Metadatos insertados Correctamente")
  }
  catch(Exception e){
    String stackTrace = Arrays.stream(e.getStackTrace())
                          .map(StackTraceElement::toString)
                          .collect(Collectors.joining(System.getProperty("line.separator")));
    debugs.add(e.toString())
    debugs.add(stackTrace)
  }
}
generateMetadatosDummy()

def generateColumnas(){
  try{
    mapper = new ObjectMapper()
    columnasJson = mapper.readTree('{"nombre": "Dummy1", "tipo": "integer"}')
    for(int i=0;i<metadatosService.getSize();i++){
      columna = Columna.newInstance()
      columna.setNombre(columnasJson.get("nombre").asString())
      columna."tipo" = "INTEGER"

      array = mapper.createArrayNode();
      array.add("VIEW_ORGANIZACION")
      columna.setPermisos(array)
      columna.setFechaCreacion(LocalDateTime.now())
      metadato = Metadato.newInstance()
      metadato.setId(i)
      columna.setMetadatos(metadato)
      columnaService.add(columna)
    }
    debugs.add("Columnas Insertadas")
  }
  catch(Exception e){
    String stackTrace = Arrays.stream(e.getStackTrace())
                          .map(StackTraceElement::toString)
                          .collect(Collectors.joining(System.getProperty("line.separator")));
    debugs.add(e.toString())
    debugs.add(stackTrace)
  }
}
generateColumnas()
debugs
