layout 'layout.tpl',
    pageTitle: 'Lista de Metadatoss',
    contentBody: {
        h1('Listado de Metadatoss')
        if(organizacionId != null){
          a(href: "/metadatoss/add?organizacionId=${organizacionId}", class: 'btn', 'Nuevo Metadatos')
        }
        else{
          a(href: "/metadatoss/add", class: 'btn', 'Nuevo Metadatos')
        }
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Catalogo')
                    th('Permisos')
                    th('FechaCreacion')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.catalogo)
                        td{
                          ul(class: 'list-group'){
                            item?.permisos.each { p ->
                              li(class:'list-group-item',p)
                            }
                          }
                        }
                        td(item.fechaCreacion)
                        td {
                            a(href: "/metadatoss/${item.id}", 'Ver')
                            span(' | ')
                            if(organizacionId != null){
                              a(href: "/metadatoss/edit/${item.id}?organizacionId=${organizacionId}", 'Editar')
                            }
                            else{
                              a(href: "/metadatoss/edit/${item.id}", 'Editar')
                            }
                            span(' | ')
                            a(href: "/columnas?metadatosId=${item.id}", 'Columnas')
                            span(' | ')
                            a(href: "/records?metadatosId=${item.id}", 'Records')
                            span(' | ')
                            form(action: "/metadatoss/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
            tfoot{
                tr {
                  td(colspan: 5) {
                    div(class: 'row'){
                      if(page - 3 >= 0){
                        a(class: 'btn col font-weight-bold', href: "/metadatoss?page=${page - 3}&organizacionId=${organizacionId}"){
                          i(class: "fa-solid fa-arrow-left"){
                          }
                        }
                      }
                      def counter = 0;
                        for(int i = page; counter < 3 && (i * 20) < size; i++) {
                            a(class: (i == page ? 'col font-weight-bold' : 'col'), 
                              href: "/metadatoss?page=${i}&organizacionId=${organizacionId}", "${i + 1}")
                            yield ' ' 
                            counter ++
                        }
                      if((page *20) + 4 < size){
                        a(class: 'btn col font-weight-bold', href: "/metadatoss?page=${page + 3}&organizacionId=${organizacionId}"){
                          i(class: "fa-solid fa-arrow-right"){
                          }
                        }
                      }
                    }
                  }
                }
                tr{
                  td(colspan: 2){
                    yield 'Pagina: ' + (page+1)
                    br{}
                    yield 'Total: ' + size
                  }
                }
            }
        }
    
}
