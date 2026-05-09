package
public class BoardRemoteDataSource {

    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public void loadCards(String levelId, OnCardsLoaded callback) {

        db.collection("boards")
                .document(levelId)
                .collection("cards")
                .get()
                .addOnSuccessListener(query -> {
                    List<Card> cards = query.toObjects(Card.class);
                    callback.onSuccess(cards);
                });
    }

    public interface OnCardsLoaded {
        void onSuccess(List<Card> cards);
    }
}