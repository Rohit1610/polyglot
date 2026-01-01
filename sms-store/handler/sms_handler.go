package handler

import (
	"encoding/json"
	"net/http"
	"strings"

	"sms-store/repository"
)

type SmsHandler struct {
	Repo *repository.SmsRepository
}

func (h *SmsHandler) GetMessages(w http.ResponseWriter, r *http.Request) {

	// URL: /v1/user/{userId}/messages
	parts := strings.Split(r.URL.Path, "/")
	userId := parts[3]

	messages, err := h.Repo.FindByUser(userId)
	if err != nil {
		http.Error(w, "Failed to fetch messages", http.StatusInternalServerError)
		return
	}

	w.Header().Set("Content-Type", "application/json")
	json.NewEncoder(w).Encode(messages)
}
