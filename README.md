Project TakeFast

Database: MYSQL
-------------------
create database take_fast;
-------------------
curl --location --request POST 'http://localhost:8085/takeFast/create/babyBeef' \
--header 'Content-Type: application/json' \
--data-raw '{
"name": "Rolinho de Carne",
"specialty": "Entrada",
"value": 5.90
}'

curl --location --request GET 'http://localhost:8085/takeFast/retrieve/babyBeef?specialty=Principal&disponibility=Sim' \
--header 'Content-Type: application/json'

curl --location --request GET 'http://localhost:8085/takeFast/babyBeef' \
--header 'Content-Type: application/json'

curl --location --request POST 'http://localhost:8085/takeFast/calculate' \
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

curl --location --request PUT 'http://localhost:8085/takeFast/update/disponibility/babyBeef?name=Rolinho De Goiaba&disponibility=Não' \
--header 'Content-Type: application/json'

curl --location --request PUT 'http://localhost:8085/takeFast/update/value/babyBeef?value=8.50&name=Rolinho De Goiaba' \
--header 'Content-Type: application/json'

curl --location --request GET 'http://localhost:8085/takefast/babybeef'

-------------------
http://192.168.15.4:8085/takefast/babybeef
http://192.168.15.4:8085/swagger-ui/index.html

-------------------

![img.png](img.png)