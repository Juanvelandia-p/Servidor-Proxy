FROM eclipse-temurin:17
 
WORKDIR /usrapp/bin
 
ENV PORT=8080
EXPOSE 8080
 
COPY target/classes ./classes
COPY target/dependency ./dependency
 
CMD ["java","-cp","./classes:./dependency/*","escuelaing.edu.co.RestServiceApplication"]