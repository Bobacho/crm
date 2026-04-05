layout 'layout.tpl',
    pageTitle:'Detalle de Record',
    contentBody: {
        h1('Detalle de Record')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Valor: '); yield item.valor }
            li { b('FechaCreacion: '); yield item.fechaCreacion }
        }
        a(href: '/records', 'Volver')
}