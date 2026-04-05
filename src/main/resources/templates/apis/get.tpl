layout 'layout.tpl',
    pageTitle:'Detalle de Api',
    contentBody: {
        h1('Detalle de Api')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Link: '); yield item.link }
            li { b('Body: '); yield item.body }
            li { b('Authentication: '); yield item.authentication }
        }
        a(href: '/apis', 'Volver')
}