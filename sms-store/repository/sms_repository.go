package repository

import (
	"context"
	"sms-store/model"

	"go.mongodb.org/mongo-driver/mongo"
)

type SmsRepository struct {
	Collection *mongo.Collection
}

func NewSmsRepository(db *mongo.Database) *SmsRepository {
	return &SmsRepository{
		Collection: db.Collection("sms"),
	}
}

func (r *SmsRepository) Save(ctx context.Context, sms model.Sms) error {
	_, err := r.Collection.InsertOne(ctx, sms)
	return err
}

func (r *SmsRepository) FindByUser(ctx context.Context, userId string) ([]model.Sms, error) {
	cursor, err := r.Collection.Find(ctx, map[string]string{"userId": userId})
	if err != nil {
		return nil, err
	}

	var result []model.Sms
	err = cursor.All(ctx, &result)
	return result, err
}
