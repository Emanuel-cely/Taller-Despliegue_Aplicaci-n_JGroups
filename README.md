Cordial saludo.
# 🚀 Taller: Despliegue de Aplicación con JGroups, Docker y AWS EC2

- Emanuel Orlando Cely Rincon

> 📘 **Resumen:**  
> Este proyecto consiste en crear una aplicacion web usando el framework JGroups donde su funcion es comunicarse de forma confiable entre si, Continuando se va a construir un container en Docker, luego se crea una maquina virtual (EC2) en AWS donde se despliega el contenedor previamente clonado de Docker Hub, tambien documentar el proceso completo de compilación, contenedorización y despliegue de una aplicación **JGroups** utilizando **Docker**, **Docker Hub** y una **instancia EC2 de AWS**.

### ✅ Requisitos para realizar el proyecto
- Conocimientos en el lenguaje de programacion Java y la herramienta Maven.  
- Tener instalado Docker Desktop.
- Tener cuenta en Docker Hub.
- Contar con una cuenta en AWS y creditos para crear una instancia.

A continuacion se explicara lo realizado:

Se crea un proyecto Java usando maven  con el siguiente comando:
- mvn archetype:generate -DgroupId=edu.escuelaing.jgroups -DartifactId=jgroups -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false

Se crea una aplicacion JGroups donde se crea 2 files: SimpleChat (Uso desde el terminal) y ChatServer (Uso en aplicativo web).

Se importa las dependencias de jgroups, Spark y gson Java donde se agrega el codigo en el file pom.xml
![alt text](image.png)

Se asegura que el proyecto copile con la version 11 de Java
![alt text](image-1.png)

Se asegura que el proyecto compile con el siguiente comando:
- mvn clean install
![alt text](image-2.png)


Se inicializa JGroups en este caso con el siguiente comando para usarlo desde el terminal:
- mvn exec:java "-Dexec.mainClass=edu.escuelaing.jgroups.SimpleChat"

Dando como resultado de la siguiente manera donde se puede observar los 2 usuarios que se estan interactuando entre si:
![alt text](image-3.png)

Para el file ChatServer se requirio implementar direfentes files: index.html, script.js y style.css.

Se inicializa JGroups en este caso con el siguiente comando para usarlo desde el navegador:
- mvn exec:java "-Dexec.mainClass=edu.escuelaing.jgroups.ChatServer"

Como quedo en la web de la siguiente manera:
![alt text](image-19.png)

--- 

**Imagenes en Docker:**

Se crea una imagen en Docker con el siguiente comando:
- docker build -t chatjgroups .

![alt text](image-20.png)

Se crea una instancias en un contenedor en Docker con el siguiente comando:
- docker run -d -p 4567:4567 --name chatjgroups-container chatjgroups

![alt text](image-4.png)

Dando como resultado: 

Chat de EmanuelCely:
![alt text](image-5.png)

Chat de Juan:
![alt text](image-6.png)

Se sube la imagen a Docker Hub con el siguiente comando:
- docker tag chatjgroups emanuelcely15/chatjgroups
- docker push emanuelcely15/chatjgroups:latest

![alt text](image-7.png)
![alt text](image-8.png)

---

**Se crea la maquina virtual en AWS:**

Se crea la instancia:

![alt text](image-9.png)

Se conecta y asi se veria la configuracion general:

![alt text](image-10.png)

Se crea una carpeta donde se almacena los pares de llaves:

![alt text](image-11.png)

Se conecta a la maquina virtual:

![alt text](image-12.png)

Se instala Docker:
- sudo yum update -y
- sudo yum install docker

![alt text](image-13.png)

Se inicia el servicio de Docker
- sudo service docker start

Se configura el usuario para que no sea necesario usar "sudo", se sale e ingresa de nuevo a la maquina:
- sudo usermod -a -G docker ec2-user

![alt text](image-14.png)

Se crea una instancia del contenedor en Docker Hub a la maquina virtual:
- docker run -d -p 80:4567 --name chatjgroups emanuelcely15/chatjgroups:latest

![alt text](image-15.png)

Se hace los cambios en el apartado de seguridad:

![alt text](image-16.png)

Se verifica que este funcionando en el navegador:

Chat de EmanuelCely15:
![alt text](image-17.png)

Chat de Juan:
![alt text](image-18.png)

**Muchas gracias.**