package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private final List<Book> bookListFull;
    private List<Book> bookListFiltered;
    private OnBookClickListener listener;

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    public BookAdapter(List<Book> bookList, OnBookClickListener listener) {
        this.bookListFull = new ArrayList<>(bookList);
        this.bookListFiltered = new ArrayList<>(bookList);
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = bookListFiltered.get(position);
        
        holder.coverLayout.setBackgroundColor(book.getCoverColor());
        holder.coverTitle.setText(book.getTitle());
        holder.coverAuthor.setText(book.getAuthor());
        holder.coverGenre.setText(book.getGenre().toUpperCase());
        
        // --- Unique Design Logic (Stable using hashCodes) ---
        int verticalOffset = Math.abs(book.getTitle().hashCode() % 5) * 30;
        FrameLayout.LayoutParams p1 = (FrameLayout.LayoutParams) holder.pattern1.getLayoutParams();
        p1.topMargin = 10 + verticalOffset;
        holder.pattern1.setLayoutParams(p1);
        
        int horizontalOffset = Math.abs(book.getAuthor().hashCode() % 4) * 15;
        FrameLayout.LayoutParams p2 = (FrameLayout.LayoutParams) holder.pattern2.getLayoutParams();
        p2.rightMargin = 10 + horizontalOffset;
        holder.pattern2.setLayoutParams(p2);
        
        holder.pattern1.setAlpha(0.05f + (Math.abs(book.getTitle().hashCode()) % 5) * 0.03f);
        holder.pattern2.setAlpha(0.05f + (Math.abs(book.getAuthor().hashCode()) % 3) * 0.04f);
        
        holder.divider.setVisibility(Math.abs(book.getTitle().hashCode()) % 2 == 0 ? View.VISIBLE : View.GONE);
        
        holder.itemView.setOnClickListener(v -> listener.onBookClick(book));
    }

    @Override
    public int getItemCount() {
        return bookListFiltered.size();
    }

    /**
     * Filters the book list based on search query and genre.
     */
    public void filter(String query, String genreFilter) {
        bookListFiltered = new ArrayList<>();
        String lowerCaseQuery = (query != null) ? query.toLowerCase().trim() : "";
        
        for (Book book : bookListFull) {
            boolean matchesQuery = lowerCaseQuery.isEmpty() || 
                    book.getTitle().toLowerCase().contains(lowerCaseQuery) ||
                    book.getAuthor().toLowerCase().contains(lowerCaseQuery);
            
            boolean matchesGenre = genreFilter == null || genreFilter.equals("All") ||
                    book.getGenre().toLowerCase().contains(genreFilter.toLowerCase());
            
            if (matchesQuery && matchesGenre) {
                bookListFiltered.add(book);
            }
        }
        notifyDataSetChanged();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        FrameLayout coverLayout;
        TextView coverTitle, coverAuthor, coverGenre;
        View pattern1, pattern2, divider;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            coverLayout = itemView.findViewById(R.id.layoutCover);
            coverTitle = itemView.findViewById(R.id.textViewCoverTitle);
            coverAuthor = itemView.findViewById(R.id.textViewCoverAuthor);
            coverGenre = itemView.findViewById(R.id.textViewCoverGenre);
            pattern1 = itemView.findViewById(R.id.viewPattern1);
            pattern2 = itemView.findViewById(R.id.viewPattern2);
            divider = itemView.findViewById(R.id.divider);
        }
    }
}
