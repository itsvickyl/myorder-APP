package com.app.myorders.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.myorders.R
import com.app.myorders.adapter.OrderAdapter
import com.app.myorders.databinding.ActivityMainBinding
import com.app.myorders.model.OrderModel
import com.app.myorders.model.OrderStatus
import com.app.myorders.utils.DummyData
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: OrderAdapter
    
    // Store current active state of filters
    private var currentTabPosition = 0
    private var currentSearchQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup views
        setupRecyclerView()
        setupSearchFilter()
        setupTabLayout()
        setupInfoBanner()
        setupBottomNavigation()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        binding.rvOrders.layoutManager = LinearLayoutManager(this)
        
        adapter = OrderAdapter(
            orders = DummyData.orders,
            onInvoiceClick = { order ->
                Toast.makeText(
                    this,
                    "Downloading invoice for order ${order.orderId}...",
                    Toast.LENGTH_SHORT
                ).show()
            },
            onBookAgainClick = { order ->
                Toast.makeText(
                    this,
                    "Re-booking trip with ${order.vehicleName}...",
                    Toast.LENGTH_SHORT
                ).show()
            },
            onMenuClick = { order, anchorView ->
                showCardPopupMenu(order, anchorView)
            }
        )
        binding.rvOrders.adapter = adapter
    }

    private fun setupSearchFilter() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentSearchQuery = s?.toString() ?: ""
                filterOrders()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupTabLayout() {
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                currentTabPosition = tab?.position ?: 0
                filterOrders()
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun setupInfoBanner() {
        binding.btnCloseInfo.setOnClickListener {
            // Collapse banner smoothly
            binding.layoutInfoBanner.animate()
                .alpha(0.0f)
                .setDuration(300)
                .withEndAction {
                    binding.layoutInfoBanner.visibility = View.GONE
                }
        }
    }

    private fun setupBottomNavigation() {
        binding.navBtnHome.setOnClickListener {
            showToast("Navigating to Home dashboard...")
        }
        
        binding.navBtnOrders.setOnClickListener {
            // Already on orders, scroll list to top
            binding.rvOrders.smoothScrollToPosition(0)
        }
        
        binding.navBtnPayments.setOnClickListener {
            showToast("Opening Payments & Wallet...")
        }
        
        binding.navBtnAccount.setOnClickListener {
            showToast("Opening Account Settings...")
        }
    }

    private fun setupClickListeners() {
        binding.btnFloatingHelp.setOnClickListener {
            showToast("Connecting you with customer support chat...")
        }
        
        binding.btnFilter.setOnClickListener {
            showToast("Filter preferences opened")
        }

        binding.btnSort.setOnClickListener {
            showToast("Sort preferences: Newest first")
        }
    }

    private fun filterOrders() {
        val filteredList = DummyData.orders.filter { order ->
            // 1. Tab Status Filter
            val matchesTab = when (currentTabPosition) {
                0 -> true // All Orders
                1 -> order.status == OrderStatus.COMPLETED
                2 -> order.status == OrderStatus.CANCELLED
                3 -> order.status == OrderStatus.BOOKED_AGAIN
                else -> true
            }

            // 2. Search Text Filter
            val matchesSearch = if (currentSearchQuery.isEmpty()) {
                true
            } else {
                order.orderId.contains(currentSearchQuery, ignoreCase = true) ||
                order.pickupLocation.contains(currentSearchQuery, ignoreCase = true) ||
                order.dropLocation.contains(currentSearchQuery, ignoreCase = true) ||
                order.vehicleName.contains(currentSearchQuery, ignoreCase = true)
            }

            matchesTab && matchesSearch
        }
        
        adapter.updateData(filteredList)
    }

    private fun showCardPopupMenu(order: OrderModel, anchor: View) {
        val popup = PopupMenu(this, anchor)
        popup.menuInflater.inflate(R.menu.menu_order_card, popup.menu)
        
        // Dynamic menu customizations depending on state
        if (order.status == OrderStatus.CANCELLED) {
            popup.menu.findItem(R.id.action_download_receipt)?.isEnabled = false
        }
        
        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_view_details -> {
                    showToast("Opening details for order ${order.orderId}")
                    true
                }
                R.id.action_download_receipt -> {
                    showToast("Downloading transaction slip for order ${order.orderId}")
                    true
                }
                R.id.action_contact_driver -> {
                    showToast("Calling shipping dispatch partner...")
                    true
                }
                R.id.action_report_issue -> {
                    showToast("Initiating ticket for order ${order.orderId}")
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
