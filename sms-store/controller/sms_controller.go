package controller

import (
	"encoding/json"
	"net/http"

	"sms-store/service"
)

type SmsController struct {
	Service *service.SmsService
}

func NewSmsController(svc *service.SmsService) *SmsController {
	return &SmsController{Service: svc}
}

func (c *SmsController) GetMessages(w http.ResponseWriter, r *http.Request) {
	userId := r.URL.Path[len("/v1/user/"):]

	data, _ := c.Service.GetUserMessages(userId)
	json.NewEncoder(w).Encode(data)
}
