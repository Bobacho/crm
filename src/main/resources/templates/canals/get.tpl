layout 'layout.tpl',
    pageTitle:'Detalle de Canal',
    contentBody: {
        h1('Detalle de Canal')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Link: '); yield item.link }
            li { b('Categoria: '); yield item.categoria }
        }
        a(href: '/canals', 'Volver')
}