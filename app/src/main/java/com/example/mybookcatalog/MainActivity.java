package com.example.mybookcatalog;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements BookAdapter.OnBookClickListener {

    private BookAdapter adapter;
    private RecyclerView recyclerView;
    private String currentSearchQuery = "";
    private String currentGenreFilter = "All";
    private TextView filterStatusText;
    
    private List<MaterialCardView> categoryCards = new ArrayList<>();
    private List<TextView> categoryLabels = new ArrayList<>();
    private List<View> categoryContainers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        filterStatusText = findViewById(R.id.currentFilterText);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Book> bookList = new ArrayList<>();
        // Vibrant Palette for Books
        bookList.add(new Book("The Last Ember", "Daniel Roth", "Historical Thriller", 
                "A former archaeologist is pulled into a deadly conspiracy when ancient secrets buried beneath Rome resurface.", Color.parseColor("#FF5252"))); // Bright Red
        bookList.add(new Book("Quantum Mirage", "Lila Chen", "Science Fiction", 
                "In a future where time travel is illegal, a rogue physicist must choose between saving the world or saving her daughter.", Color.parseColor("#2196F3"))); // Bright Blue
        bookList.add(new Book("Roots & Wings", "Maria Esteban", "Literary Fiction", 
                "A moving generational story of a Cuban-American family searching for identity, belonging, and redemption.", Color.parseColor("#00E676"))); // Bright Green
        bookList.add(new Book("The Mind Sculptor", "Dr. Evan Shaw", "Psychology", 
                "A groundbreaking look at neuroplasticity and how you can rewire your brain for success and happiness.", Color.parseColor("#FF4081"))); // Bright Pink
        bookList.add(new Book("Inkbound", "J.R. Faulkner", "Fantasy", 
                "A young librarian discovers that ancient books can open portals to other worlds—but not all stories have happy endings.", Color.parseColor("#7C4DFF"))); // Bright Purple
        bookList.add(new Book("Startup Savage", "Nicole Vega", "Business",
                "A brutally honest guide to launching a tech startup in the real world, full of failures, pivots, and unexpected wins.", Color.parseColor("#00BFA5"))); // Vibrant Teal
        bookList.add(new Book("Beneath Crimson Skies", "Tomasz Novak", "Historical Fiction",
                "The intertwined lives of resistance fighters, spies, and survivors during the Nazi occupation of Warsaw.", Color.parseColor("#FF6D00"))); // Deep Orange
        bookList.add(new Book("The Art of Stillness", "Tara Bell", "Self-Help",
                "Learn how to find peace in a chaotic world by mastering the ancient wisdom of stillness.", Color.parseColor("#FBC02D"))); // Yellow
        bookList.add(new Book("Neon Ghosts", "Khalid Jones", "Urban Fantasy",
                "A private investigator with the ability to see spirits uncovers a supernatural conspiracy beneath the city's neon lights.", Color.parseColor("#00B0FF"))); // Light Blue
        bookList.add(new Book("Eat Green, Live Clean", "Dr. Sanjay Patel", "Health",
                "A practical guide to plant-based nutrition and detox living, backed by science and easy recipes.", Color.parseColor("#8BC34A"))); // Light Green

        adapter = new BookAdapter(bookList, this);
        recyclerView.setAdapter(adapter);

        setupSearch();
        setupFilters();
        setupControls();
    }

    private void setupSearch() {
        TextInputEditText searchEditText = findViewById(R.id.searchEditText);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearchQuery = s.toString();
                applyFilters();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupFilters() {
        addCategory(R.id.btnCatAll, R.id.catAll, R.id.labelAll, "All");
        addCategory(R.id.btnCatThriller, R.id.catThriller, R.id.labelThriller, "Thriller");
        addCategory(R.id.btnCatFiction, R.id.catFiction, R.id.labelFiction, "Fiction");
        addCategory(R.id.btnCatFantasy, R.id.catFantasy, R.id.labelFantasy, "Fantasy");
        addCategory(R.id.btnCatBusiness, R.id.catBusiness, R.id.labelBusiness, "Business");
        addCategory(R.id.btnCatSelfHelp, R.id.catSelfHelp, R.id.labelHealth, "Self-Help");

        updateGenreFilter("All", findViewById(R.id.catAll), findViewById(R.id.labelAll));
    }

    private void addCategory(int containerId, int cardId, int labelId, String genre) {
        View container = findViewById(containerId);
        MaterialCardView card = findViewById(cardId);
        TextView label = findViewById(labelId);
        categoryContainers.add(container);
        categoryCards.add(card);
        categoryLabels.add(label);
        container.setOnClickListener(v -> updateGenreFilter(genre, card, label));
    }

    private void updateGenreFilter(String genre, MaterialCardView selectedCard, TextView selectedLabel) {
        currentGenreFilter = genre;
        filterStatusText.setText(genre.equals("All") ? "All Books" : "Genre: " + genre);
        for (int i = 0; i < categoryCards.size(); i++) {
            MaterialCardView card = categoryCards.get(i);
            TextView label = categoryLabels.get(i);
            if (card == selectedCard) {
                card.setStrokeWidth(4);
                card.setStrokeColor(getResources().getColor(R.color.primary, getTheme()));
                card.setAlpha(1.0f);
                label.setTextColor(getResources().getColor(R.color.primary, getTheme()));
                label.setAlpha(1.0f);
            } else {
                card.setStrokeWidth(0);
                card.setAlpha(0.6f);
                label.setTextColor(Color.GRAY);
                label.setAlpha(0.7f);
            }
        }
        applyFilters();
    }

    private void applyFilters() {
        adapter.filter(currentSearchQuery, currentGenreFilter);
    }

    private void setupControls() {
        MaterialButtonToggleGroup toggleGroup = findViewById(R.id.layoutToggle);
        toggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                if (checkedId == R.id.btnGrid) {
                    recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
                } else if (checkedId == R.id.btnList) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(this));
                }
            }
        });
    }

    @Override
    public void onBookClick(Book book) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("book", book);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
