 layout 'layout.tpl',
  pageTitle: 'Edit Excel ',
  contentBody: {
  h1('Editar Excel')
        form(action: "/excels/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', value: item.link, id: 'link')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/excels', 'Cancelar')
    }
}