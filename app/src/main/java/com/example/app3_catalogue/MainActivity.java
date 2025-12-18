package com.example.app3_catalogue;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private Map<String, ArrayList<CatalogueItem>> catalogues = new LinkedHashMap<>();
    private ArrayList<CatalogueItem> activeItems;

    private ViewPager2 viewPager;
    private CataloguePagerAdapter pagerAdapter;
    private ImageButton btnPrev, btnNext;
    private MaterialAutoCompleteTextView dropdown;

    private RecyclerView thumbnailRecyclerView;
    private ThumbnailAdapter thumbnailAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Build catalogue data
        buildCatalogues();

        // Find views
        viewPager = findViewById(R.id.viewPager);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        dropdown = findViewById(R.id.catalogueDropdown);
        thumbnailRecyclerView = findViewById(R.id.thumbnailRecyclerView);

        // Set up dropdown for user to pick a catalogue
        String[] catalogueNames = catalogues.keySet().toArray(new String[0]);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, catalogueNames);
        dropdown.setAdapter(adapter);
        dropdown.setText("Recipe Catalogue", false);

        // Set default catalogue
        activeItems = catalogues.get("Recipe Catalogue");
        if (activeItems == null) activeItems = new ArrayList<>();

        // Set up ViewPager adapter
        pagerAdapter = new CataloguePagerAdapter(activeItems);
        viewPager.setAdapter(pagerAdapter);

        // Set up thumbnail scroller
        setupThumbnailScroller();

        // Dropdown selection listener
        dropdown.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCatalogue = catalogueNames[position];
            switchCatalogue(selectedCatalogue);
        });

        // Button navigation
        btnPrev.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current > 0) viewPager.setCurrentItem(current - 1, true);
        });

        btnNext.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            int last = pagerAdapter.getItemCount() - 1;
            if (current < last) viewPager.setCurrentItem(current + 1, true);
        });

        // Update button states on page change
        updateNavButtons(0);
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateNavButtons(position);
            }
        });
    }

    private void setupThumbnailScroller() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        thumbnailRecyclerView.setLayoutManager(layoutManager);

        thumbnailAdapter = new ThumbnailAdapter(activeItems, position -> {
            viewPager.setCurrentItem(position, true);
        });
        thumbnailRecyclerView.setAdapter(thumbnailAdapter);
    }

    private void switchCatalogue(String catalogueName) {
        activeItems = catalogues.get(catalogueName);
        if (activeItems == null) activeItems = new ArrayList<>();

        pagerAdapter = new CataloguePagerAdapter(activeItems);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setCurrentItem(0, false);
        updateNavButtons(0);

        // Update thumbnails
        thumbnailAdapter = new ThumbnailAdapter(activeItems, position -> {
            viewPager.setCurrentItem(position, true);
        });
        thumbnailRecyclerView.setAdapter(thumbnailAdapter);
    }

    private void updateNavButtons(int position) {
        int last = pagerAdapter.getItemCount() - 1;
        btnPrev.setEnabled(position > 0);
        btnNext.setEnabled(position < last);

        btnPrev.setAlpha(btnPrev.isEnabled() ? 1f : 0f);
        btnNext.setAlpha(btnNext.isEnabled() ? 1f : 0f);
    }

    private void buildCatalogues() {
        ArrayList<CatalogueItem> recipes = new ArrayList<>();

        recipes.add(new CatalogueItem("Spaghetti Bolognese","Boil the spaghetti in salted water until al dente, then heat olive oil in a pan and cook the onion until soft. Add the garlic, followed by the minced beef, and cook until browned. Stir in the tomatoes, tomato purée, salt, pepper, and herbs, then simmer for 15–20 minutes. Drain the pasta and serve with the sauce.", R.drawable.recipe_spaghetti_bolognese));

        recipes.add(new CatalogueItem("Chicken Curry", "Heat oil in a pan and fry the onion until golden, then add the garlic and ginger and cook briefly. Stir in the curry powder, add the chicken, and cook until sealed. Add the tomatoes, salt, and water or stock, then simmer for 20–25 minutes until the chicken is fully cooked. Garnish with coriander and serve.", R.drawable.recipe_chicken_curry));

        recipes.add(new CatalogueItem("Vegetable Stir Fry", "Heat oil in a hot wok or pan, add the onion, garlic, and ginger, and stir quickly. Add the vegetables and cook for a few minutes until just tender. Stir in soy sauce, salt, and pepper, finish with sesame oil and spring onions, and serve immediately.", R.drawable.recipe_veg_stir_fry));

        recipes.add(new CatalogueItem("Omelette", "Beat the eggs with salt, pepper, and a little milk, then heat butter or oil in a frying pan. Cook the onion and mushrooms briefly, pour in the eggs, and cook gently. Add cheese and tomatoes, fold the omelette once set, and serve hot.", R.drawable.recipe_omellete));

        recipes.add(new CatalogueItem("Tomato Soup", "Heat olive oil in a pot and cook the onion until soft, then add the garlic. Stir in the tomatoes, stock, salt, pepper, and a little sugar, and simmer for 15–20 minutes. Blend until smooth, stir in cream if using, add basil, and serve warm.", R.drawable.recipe_tomato_soup));

        ArrayList<CatalogueItem> animals = new ArrayList<>();

        animals.add(new CatalogueItem("Bird", "Birds are warm-blooded animals with feathers, wings, and beaks that live in almost every part of the world. Fun facts: many birds have hollow bones to help them fly, some can sleep while flying, and birds are the only animals with feathers.", R.drawable.animal_bird));

        animals.add(new CatalogueItem("Cat", "Cats are small carnivorous mammals often kept as pets and are known for their agility and sharp senses. Fun facts: cats sleep for up to 16 hours a day, can turn their ears 180 degrees, and use their whiskers to judge spaces.", R.drawable.animal_cat));

        animals.add(new CatalogueItem("Dolphin", "Dolphins are intelligent marine mammals that live in oceans and breathe air through a blowhole. Fun facts: dolphins use echolocation to find food, live in social groups called pods, and have unique whistles that act like names.", R.drawable.animal_dolphin));

        animals.add(new CatalogueItem("Gecko", "Geckos are small reptiles commonly found in warm climates and are famous for climbing walls and ceilings. Fun facts: geckos can regrow their tails, stick to surfaces without glue, and some species can make chirping sounds.", R.drawable.animal_gecko));

        animals.add(new CatalogueItem("Mouse", "Mice are small rodents with round ears and long tails that can adapt to many environments. Fun facts: mice can squeeze through tiny gaps, have excellent memories, and communicate using sounds humans cannot hear.", R.drawable.animal_mouse));

        catalogues.put("Recipe Catalogue", recipes);
        catalogues.put("Animal Catalogue", animals);
    }


}