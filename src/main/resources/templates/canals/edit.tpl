 layout 'layout.tpl',
  pageTitle: 'Edit Canal ',
  contentBody: {
  h1('Editar Canal')
        form(action: "/canals/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', value: item.link, id: 'link')
            }
            p {
                label(for: 'categoria', 'Categoria : ')
                input(type: 'text', name: 'categoria', value: item.categoria, id: 'categoria')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/canals', 'Cancelar')
    }
}