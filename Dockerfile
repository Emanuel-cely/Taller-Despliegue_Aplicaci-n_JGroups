FROM openjdk:17
WORKDIR /usrapp/bin
ENV PORT=4567
COPY /target/classes /usrapp/bin/classes
COPY /target/dependency /usrapp/bin/dependency
EXPOSE 4567
CMD ["java","-cp","./classes:./dependency/*","edu.escuelaing.jgroups.ChatServer"]