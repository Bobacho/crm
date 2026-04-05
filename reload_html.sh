#!/bin/bash

curl -X POST http://localhost:8080/admin/run?file=remove_html
curl -X POST http://localhost:8080/admin/run?file=get_html
