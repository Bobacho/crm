layout 'layout.tpl',
    pageTitle: 'Lista de Usuarios',
    contentBody: {
        h1('Listado de Usuarios')
        if(organizacionId != null){
          a(href: "/usuarios/add?organizacionId=${organizacionId}", 'Nuevo Usuario')
        }
        else{
          a(href: '/usuarios/add', class: 'btn', 'Nuevo Usuario')
        }
        table {
            thead {
                tr {
                    th('Id')
                    th('NombreUsuario')
                    th('Password')
                    th('Permisos')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombreUsuario)
                        td(item.password)
                        td{
                          ul(class:'list-group'){
                            for(permiso in item.permisos){
                              li(class: 'list-group-item',permiso)
                            }
                          }
                        }
                        td {
                            a(href: "/usuarios/${item.id}", 'Ver')
                            span(' | ')
                            if(organizacionId != null){
                              a(href: "/usuarios/edit/${item.id}?organizacionId=${organizacionId}", 'Editar')
                            }
                            else{
                              a(href: "/usuarios/edit/${item.id}?organizacionId=${organizacionId}", 'Editar')
                            }
                            span(' | ')
                            form(action: "/usuarios/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
            tfoot {
              tr {
                  td(colspan: 5) {
                    div(class: 'row'){
                      if(page - 3 >= 0){
                        a(class: 'btn col font-weight-bold', href: "/usuarios?page=${page - 3}&organizacionId=${organizacionId}"){
                          i(class: "fa-solid fa-arrow-left"){
                          }
                        }
                      }
                      def counter = 0;
                        for(int i = page; counter < 3 && (i * 20) < size; i++) {
                            a(class: (i == page ? 'col font-weight-bold' : 'col'), 
                              href: "/usuarios?page=${i}&organizacionId=${organizacionId}", "${i + 1}")
                            yield ' ' 
                            counter ++
                        }
                      if((page *20) + 4 < size){
                        a(class: 'btn col font-weight-bold', href: "/usuarios?page=${page + 3}&organizacionId=${organizacionId}"){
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
