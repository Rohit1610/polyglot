package main

import (
	"log"
	"net/http"

	"sms-store/config"
	"sms-store/controller"
	"sms-store/kafka"
	"sms-store/repository"
	"sms-store/service"
)

func main() {
	db := config.ConnectMongo()

	repo := repository.NewSmsRepository(db)
	svc := service.NewSmsService(repo)

	go kafka.StartConsumer(svc)

	ctrl := controller.NewSmsController(svc)
	http.HandleFunc("/v1/user/", ctrl.GetMessages)

	log.Println("🚀 HTTP server running on :8081")
	log.Fatal(http.ListenAndServe(":8081", nil))
}
