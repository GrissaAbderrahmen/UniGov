package com.unigov.repository;

import com.unigov.entity.Message;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends MongoRepository<Message, String> {

    @Query("{ '$or': [ { 'senderId': ?0, 'recipientId': ?1 }, { 'senderId': ?1, 'recipientId': ?0 } ] }")
    List<Message> findConversation(String userId1, String userId2);

    List<Message> findBySenderIdOrRecipientIdOrderByTimestampDesc(String senderId, String recipientId);

    long countByRecipientIdAndSenderIdAndIsReadFalse(String recipientId, String senderId);

    long countByRecipientIdAndIsReadFalse(String recipientId);

    List<Message> findByRecipientIdAndSenderIdAndIsReadFalse(String recipientId, String senderId);
}
