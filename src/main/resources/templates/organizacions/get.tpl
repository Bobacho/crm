layout 'layout.tpl',
    pageTitle:'Detalle de Organizacion',
    contentBody: {
        h1('Detalle de Organizacion')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
        }
        a(href: '/organizacions', 'Volver')
}