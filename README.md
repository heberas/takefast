Project TakeFast

Database: MYSQL
-------------------
create database take_fast;

desc baby_beef;

select * from baby_beef order by specialty;

select id, created, disponibility, name, specialty, update_disponibility, value from baby_beef where specialty = 'Principal';

select id from baby_beef p where p.name like '%Rolinho+de+Goiaba%';

update baby_beef set disponibility = 'Sim' where id = '1';

delete from baby_beef where id = 1;

-------------------

curl --location --request POST 'http://localhost:8080/takeFast/create/babyBeef' \
--header 'Content-Type: application/json' \
--data-raw '{
"name": "Rolinho de Carne",
"specialty": "Entrada",
"value": 5.90
}'

curl --location --request GET 'http://localhost:8080/takeFast/retrieve/babyBeef?specialty=Principal&disponibility=Sim' \
--header 'Content-Type: application/json'

curl --location --request GET 'http://localhost:8080/takeFast/babyBeef' \
--header 'Content-Type: application/json'

curl --location --request POST 'http://localhost:8080/takeFast/calculate' \
--header 'Content-Type: application/json' \
--data-raw '[
{
"name": "Yakisoba",
"value": "10.0",
"qtde": 2,
"table": 1
},
{
"name": "Moqueca",
"value": "10.0",
"qtde": 3,
"table": 1
},
{
"name": "Rolinho",
"value": "10.50",
"qtde": 2,
"table": 1
}
]'

curl --location --request PUT 'http://localhost:8080/takeFast/update/disponibility/babyBeef?name=Rolinho De Goiaba&disponibility=Não' \
--header 'Content-Type: application/json'

curl --location --request PUT 'http://localhost:8080/takeFast/update/value/babyBeef?value=8.50&name=Rolinho De Goiaba' \
--header 'Content-Type: application/json'

curl --location --request GET 'http://localhost:8080/takefast/babybeef'

-------------------
http://192.168.15.4:8085/takefast
http://192.168.15.4:8085/takefast/babybeef
http://192.168.15.4:8085/swagger-ui/index.html
-------------------