package com.infix.gamelatthe.data.source;

public class FirestoreDataSource {

    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public void loadLevels(OnLevelsLoaded callback) {
        db.collection("boards")
                .get()
                .addOnSuccessListener(query -> {
                    List<Level> list = query.toObjects(Level.class);
                    callback.onSuccess(list);
                });
    }

    public interface OnLevelsLoaded {
        void onSuccess(List<Level> levels);
    }
}
}