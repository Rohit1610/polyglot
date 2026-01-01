package model

type Sms struct {
	UserID      string `json:"userId" bson:"userId"`
	PhoneNumber string `json:"phoneNumber" bson:"phoneNumber"`
	Message     string `json:"message" bson:"message"`
	Timestamp   int64  `json:"timestamp" bson:"timestamp"`
}
