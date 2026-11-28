# Hibernate Básico

El siguiente proyecto lee el fichero [datos/alumnos.csv](datos/alumnos.csv) y lo ingesta en la tabla alumnos mediante el uso de Hibernates

El proyecto configura Hibernetes mediante ficheros XML sin el uso de anotaciones. Por ejemplo el fichero [Alumno.hbm.xml](src/main/resources/Alumno.hbm.xml) define la relación entre la clase POJO [Alumno.java](src/main/java/me/accesoadatos/hibernatesbasico/model/Alumno.java)

## Ejecución

Primero es importante crear los contendores. Dentro de la carpeta contenedores ejecutamos el siguiente comando

```shell
docker compose up --build -d
```

## Contenedores:

La configuración de contenedores definidas en [docker-compose.yml](docker-compose/docker-compose.yml) es:
- mariadb:11.4 -> Contenedor de base de datos `MARIADB_DATABASE: hibernatebasico_db`
- phpmyadmin -> Conetenedor cliente Web para MariaDB con URL: [localhost:8080](http://localhost:8080)


## Limpieza del entorno

Parada y eliminación de los contenedores

```shell
docker compose stop
docker compose rm -f
```

Eliminado de los volumunes de datos

```shell
docker volume rm -f $(docker compose volumes -q)

```