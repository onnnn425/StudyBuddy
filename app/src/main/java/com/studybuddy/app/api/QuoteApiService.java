package com.studybuddy.app.api;

import retrofit2.Call;
import retrofit2.http.GET;

public interface QuoteApiService {

    @GET("random")
    Call<QuoteResponse> getRandomQuote();

    class QuoteResponse {
        private String _id;
        private String content;
        private String author;

        public QuoteResponse() {
        }

        public String get_id() {
            return _id;
        }

        public void set_id(String _id) {
            this._id = _id;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }
    }
}
