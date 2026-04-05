 layout 'layout.tpl',
        pageTitle: 'Insertar Excel',
        contentBody: {
        h1('Agregar Excel')
        form(action: '/excels/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', id: 'link')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/excels', 'Cancelar')
    }
}