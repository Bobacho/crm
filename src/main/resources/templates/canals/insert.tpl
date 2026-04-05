 layout 'layout.tpl',
        pageTitle: 'Insertar Canal',
        contentBody: {
        h1('Agregar Canal')
        form(action: '/canals/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', id: 'link')
            }
            p {
                label(for: 'categoria', 'Categoria : ')
                input(type: 'text', name: 'categoria', id: 'categoria')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/canals', 'Cancelar')
    }
}