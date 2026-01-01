package service

import (
	"context"
	"log"
	"time"

	"sms-store/model"
	"sms-store/repository"
)

type SmsService struct {
	Repo *repository.SmsRepository
}

func NewSmsService(repo *repository.SmsRepository) *SmsService {
	return &SmsService{Repo: repo}
}

func (s *SmsService) Store(sms model.Sms) {
	sms.Timestamp = time.Now().Unix()

	err := s.Repo.Save(context.Background(), sms)
	if err != nil {
		log.Println("❌ Mongo insert failed:", err)
		return
	}

	log.Println("✅ Stored SMS for:", sms.UserID)
}

func (s *SmsService) GetUserMessages(userId string) ([]model.Sms, error) {
	return s.Repo.FindByUser(context.Background(), userId)
}
