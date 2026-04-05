layout 'layout.tpl',
    pageTitle: 'Lista de Organizacions',
    contentBody: {
        h1('Listado de Organizacions')
        a(href: '/organizacions/add', class: 'btn', 'Nuevo Organizacion')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td {
                            a(href: "/organizacions/${item.id}", 'Ver')
                            yield ' | '
                            a(href: "/organizacions/edit/${item.id}", 'Editar')
                            yield ' | '
                            a(href: "/usuarios?organizacionId=${item.id}", 'Usuarios')
                            yield ' | '
                            a(href: "/metadatoss?organizacionId=${item.id}", 'Metadatos')
                            yield ' | '
                            form(action: "/organizacions/delete/${item.id}", method: 'POST', style: 'display:inline') {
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
                          a(class: 'btn col font-weight-bold', href: "/organizacions?page=${page - 3}"){
                            i(class: "fa-solid fa-arrow-left"){
                            }
                          }
                        }
                        def counter = 0;
                          for(int i = page; counter < 3 && (i * 20) < size; i++) {
                              a(class: (i == page ? 'col font-weight-bold' : 'col'), 
                                href: "/organizacions?page=${i}", "${i + 1}")
                              yield ' ' 
                              counter ++
                          }
                        if((page *20) + 4 < size){
                          a(class: 'btn col font-weight-bold', href: "/organizacions?page=${page + 3}"){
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
