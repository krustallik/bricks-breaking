package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Comment;
import sk.tuke.bricksbreaking.entity.Score;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
@Transactional
public class CommentServiceJPA implements CommentService {

    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public void addComment(Comment comment) {
        entityManager.persist(comment);
    }

    @Override
    public List<Comment> getComments(String game) {
        var comments = entityManager.createQuery("select c from Comment c where c.game = :game order by c.commentedOn desc", Comment.class)
                .setParameter("game", game)
                .setMaxResults(10)
                .getResultList();
        return comments;
    }

    @Override
    public void reset() {
        entityManager.createNativeQuery("DELETE FROM comment").executeUpdate();
    }
}
