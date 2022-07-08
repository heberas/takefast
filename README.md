Project TakeFast

Banco de Dados: MYSQL

curl --location --request POST 'http://localhost:8080/takeFast/create/petiscoPartner' \
--header 'Content-Type: application/json' \
--data-raw '{
    "name": "Rolinho+De+Queijo",
    "value": 5.88
}'

curl --location --request GET 'http://localhost:8080/takeFast/retrieve/petiscoPartner' \
--header 'Content-Type: application/json'


