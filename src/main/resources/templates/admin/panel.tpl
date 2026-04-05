layout "layout.tpl",
	pageTitle: "Panel de administrador",
	contentBody: {
		section(class: "container"){
			div(class:"organizacion"){
				h1{
					yield organizacion.nombre
				}
				span{
					yield numeroPaginasWeb
				}
				span{
					yield numeroUsuarios
				}
			}
			div(class:"usuarios"){

			}
			div(class:"eventos"){

			}
			div(class: "graficas"){
			}
		}
	}
