package dao;

import model.Subscription;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubscriptionDAO {
    private Connection conn;

    public SubscriptionDAO(Connection conn) {
        this.conn = conn;
    }

    public void addSubscription(Subscription subscription) {
        String sql = "INSERT INTO subscriptions (plan_name, price, duration_months, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, subscription.getPlanName());
            ps.setDouble(2, subscription.getPrice());
            ps.setInt(3, subscription.getDurationMonths());
            ps.setString(4, subscription.getDescription());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                subscription.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateSubscription(Subscription subscription) {
        String sql = "UPDATE subscriptions SET plan_name = ?, price = ?, duration_months = ?, description = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, subscription.getPlanName());
            ps.setDouble(2, subscription.getPrice());
            ps.setInt(3, subscription.getDurationMonths());
            ps.setString(4, subscription.getDescription());
            ps.setInt(5, subscription.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteSubscription(int id) {
        String sql = "DELETE FROM subscriptions WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Subscription getSubscriptionById(int id) {
        String sql = "SELECT id, plan_name, price, duration_months, description FROM subscriptions WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Subscription subscription = new Subscription();
                subscription.setId(rs.getInt("id"));
                subscription.setPlanName(rs.getString("plan_name"));
                subscription.setPrice(rs.getDouble("price"));
                subscription.setDurationMonths(rs.getInt("duration_months"));
                subscription.setDescription(rs.getString("description"));
                return subscription;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Subscription> getAllSubscriptions() {
        List<Subscription> subscriptions = new ArrayList<>();
        String sql = "SELECT id, plan_name, price, duration_months, description FROM subscriptions";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Subscription subscription = new Subscription();
                subscription.setId(rs.getInt("id"));
                subscription.setPlanName(rs.getString("plan_name"));
                subscription.setPrice(rs.getDouble("price"));
                subscription.setDurationMonths(rs.getInt("duration_months"));
                subscription.setDescription(rs.getString("description"));
                subscriptions.add(subscription);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subscriptions;
    }
}