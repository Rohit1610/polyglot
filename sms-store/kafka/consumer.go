package kafka

import (
	"context"
	"encoding/json"
	"log"

	"sms-store/config"
	"sms-store/model"
	"sms-store/service"
)

func StartConsumer(svc *service.SmsService) {
	reader := config.NewKafkaReader()
	log.Println("🚀 Kafka consumer started")

	for {
		msg, err := reader.ReadMessage(context.Background())
		if err != nil {
			log.Println("❌ Kafka error:", err)
			continue
		}

		log.Println("📩 Raw:", string(msg.Value))

		var sms model.Sms
		if err := json.Unmarshal(msg.Value, &sms); err != nil {
			log.Println("❌ JSON error:", err)
			continue
		}

		svc.Store(sms)
	}
}
