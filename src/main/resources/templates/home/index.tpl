yieldUnescaped('<!DOCTYPE  html>')
html{
	head{
		link(rel: 'stylesheet', href: '/css/index.css')
	}
	body{
		nav{
			
			a(class: "button-rounded", href: "#sobre-nosotros"){
				yield "Nosotros"
			}
			a(class: "button-rounded", href: "#caracteristicas"){
				yield "Caracteristicas"
			}
			a(class: "button-rounded", href: "#precios"){
				yield "Precios"
			}
			a(class: "button-rounded", href: "#contacto"){
				yield "Contacto"
			}
			if(authenticated != null && authenticated){
				a(class: "button-rounded", id: "consola"){
					yield "Ir a la consola"
				}
			}
			else{
				a(class: "button-rounded", id: "login", href: "/login"){
					yield "Login"
				}
			}
		}
		section{
			h1{
				yield 'El CRM que estabas esperando'
			}
			img()
			img()
			p{
				Nosotros somos una pequena startup que estamos aqui para proveerte una solucion a la integracion de tus sistemas
			}
		}
		section{
			h2{
				Caracteristicas principales del crm
			}
		}
	}
	footer{
	
	}
}
