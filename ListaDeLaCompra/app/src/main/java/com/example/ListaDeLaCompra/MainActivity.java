
package com.example.ListaDeLaCompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText edtNombreArticulo;
    private EditText edtCantidad;
    private Spinner spinnerImagenes;
    private Button btnAgregar;
    private ListView listViewCompra;

    private ArrayList<Item> lista;
    private ShoppingListAdapter adapter;

    private String[] nombresImagenes;

    int[] imagenes = {
            R.drawable.cesta,
            R.drawable.bebida,
            R.drawable.comida
    };
    private static final int OPCION_ANADIR = 1;
    private static final int OPCION_ELIMINAR = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombreArticulo = findViewById(R.id.edtNombreArticulo);
        edtCantidad = findViewById(R.id.edtCantidad);
        spinnerImagenes = findViewById(R.id.spinnerImagenes);
        btnAgregar = findViewById(R.id.btnAgregar);
        listViewCompra = findViewById(R.id.listViewCompra);

        // Obtener los nombres de las imágenes según el idioma
        nombresImagenes = getResources().getStringArray(
                R.array.opciones_imagenes);

        // Crear la lista de la compra
        lista = new ArrayList<>();

        // Crear el adaptador del ListView
        adapter = new ShoppingListAdapter(this, lista);

        listViewCompra.setAdapter(adapter);

        // Configurar el Spinner
        configurarSpinner();

        // Registrar el menú contextual
        registerForContextMenu(listViewCompra);

        // Botón para añadir artículos
        btnAgregar.setOnClickListener(v -> anadirArticulo());
    }

    // Configurar Spinner con imágenes
    private void configurarSpinner() {

        BaseAdapter spinnerAdapter = new BaseAdapter() {

            @Override
            public int getCount() {
                return nombresImagenes.length;
            }

            @Override
            public Object getItem(int position) {
                return nombresImagenes[position];
            }

            @Override
            public long getItemId(int position) {
                return position;
            }

            @Override
            public View getView(int position, View convertView,
                                android.view.ViewGroup parent) {

                return crearVistaSpinner(position, parent);
            }

            @Override
            public View getDropDownView(int position, View convertView,
                                        android.view.ViewGroup parent) {

                return crearVistaSpinner(position, parent);
            }

            private View crearVistaSpinner(int position,
                                           android.view.ViewGroup parent) {

                View vista = getLayoutInflater().inflate(
                        R.layout.spinner_item, parent, false);

                ImageView imagen =
                        vista.findViewById(R.id.imagenSpinner);

                TextView texto =
                        vista.findViewById(R.id.txtSpinner);

                imagen.setImageResource(imagenes[position]);
                texto.setText(nombresImagenes[position]);

                return vista;
            }
        };

        spinnerImagenes.setAdapter(spinnerAdapter);
    }

    // Añadir artículo a la lista
    private void anadirArticulo() {

        String nombre = edtNombreArticulo.getText().toString().trim();

        String cantidadTexto =
                edtCantidad.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this,
                    getString(R.string.nombre_articulo_vacio),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (cantidadTexto.isEmpty()) {
            Toast.makeText(this,
                    getString(R.string.cantidad_vacia),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad;

        try {
            cantidad = Integer.parseInt(cantidadTexto);
        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    getString(R.string.cantidad_invalida),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (cantidad <= 0) {
            Toast.makeText(this,
                    getString(R.string.cantidad_mayor_cero),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Obtener la imagen seleccionada en el Spinner
        int posicion = spinnerImagenes.getSelectedItemPosition();
        int imagen = imagenes[posicion];

        // Crear el artículo con nombre, cantidad e imagen
        Item item = new Item(nombre, cantidad, imagen);

        lista.add(item);

        adapter.notifyDataSetChanged();

        // Limpiar los campos
        edtNombreArticulo.setText("");
        edtCantidad.setText("");

        Toast.makeText(this,
                getString(R.string.articulo_anadido),
                Toast.LENGTH_SHORT).show();
    }

    // Crear el menú contextual
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle(R.string.opciones_articulo);

        menu.add(0, OPCION_ANADIR, 0, R.string.anadir);

        menu.add(0, OPCION_ELIMINAR, 1, R.string.eliminar);
    }

    // Gestionar las opciones del menú contextual
    @Override
    public boolean onContextItemSelected(MenuItem itemMenu) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) itemMenu.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(itemMenu);
        }

        int posicion = info.position;

        if (posicion < 0 || posicion >= lista.size()) {
            return super.onContextItemSelected(itemMenu);
        }

        Item itemSeleccionado = lista.get(posicion);

        if (itemMenu.getItemId() == OPCION_ANADIR) {

            Item nuevoItem = new Item(
                    itemSeleccionado.getNombre(),
                    itemSeleccionado.getCantidad(),
                    itemSeleccionado.getImagenRes()
            );

            lista.add(nuevoItem);

            adapter.notifyDataSetChanged();

            Toast.makeText(this,
                    getString(R.string.articulo_anadido),
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        if (itemMenu.getItemId() == OPCION_ELIMINAR) {

            lista.remove(posicion);

            adapter.notifyDataSetChanged();

            Toast.makeText(this,
                    getString(R.string.articulo_eliminado),
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        return super.onContextItemSelected(itemMenu);
    }
}
