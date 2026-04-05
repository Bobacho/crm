 layout 'layout.tpl',
        pageTitle: 'Insertar Record',
        contentBody: {
        h1('Agregar Record')
        form(action: '/records/add', method: 'POST') {
            for(columna in columnas){
              div(class: 'row') {
                label(for: "${columna.nombre}", "${columna.nombre}")
                input(type: "${columna.tipo}", id: "${columna.nombre}", class: "columna")
              }
            }
            input(type: 'hidden', name: 'valor', id: 'valor')
						input(type: 'hidden', name: 'idMetadatos', id: 'idMetadatos',value: '${metadatosId}')
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'datetime-local', name: 'fechaCreacion', id: 'fechaCreacion')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/records', 'Cancelar')
          script{
            yieldUnescaped "let tipos = ${tipos.stream().map(t -> "'" + t + "'").toList()}"
          }
          yieldUnescaped('<script src="/js/record/insert.js"></script>')
        }
}
