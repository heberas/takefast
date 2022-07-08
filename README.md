Project TakeFast

Banco de Dados: MYSQL

curl --location --request POST 'http://localhost:8080/takeFast/create/petiscoPartner' \
--header 'Content-Type: application/json' \
--data-raw '{
"name": "Rolinho+De+Goiaba",
"value": 5.88
}'

curl --location --request GET 'http://localhost:8080/takeFast/retrieve/petiscoBabyBeef' \
--header 'Content-Type: application/json'

curl --location --request GET 'http://localhost:8080/takeFast/petiscoBabyBeef' \
--header 'Content-Type: application/json'

curl --location --request PUT 'http://localhost:8080/takeFast/update/disponibility/petiscoBabyBeef?name=Rolinho De Goiaba&disponibility=true' \
--header 'Content-Type: application/json'

curl --location --request PUT 'http://localhost:8080/takeFast/update/value/petiscoBabyBeef?value=8.50&name=Rolinho De Goiaba' \
--header 'Content-Type: application/json'






