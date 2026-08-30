import React, { useState, useEffect } from 'react';
import { 
  View, Text, TextInput, TouchableOpacity, StyleSheet, 
  ActivityIndicator, ScrollView, Switch, SafeAreaView 
} from 'react-native';

// --- CONSTANTES DE DESIGN (THEME) ---
const COLORS = {
  background: '#0A0A0A',
  primary: '#FF0055', // Rosa Neon 🎀
  secondary: '#00F2FF', // Cyan de Rede
  surface: '#1A1A1A',
  text: '#FFFFFF',
  textDim: '#A0A0A0',
  error: '#FF3333',
  success: '#00FF7F',
};

const DNS_DATA = {
  ANDROID: "https://dns.obitoffz.net/v1/android-opt",
  IOS: "https://dns.obitoffz.net/v1/ios-opt"
};

// --- COMPONENTE PRINCIPAL (APP CONTROLLER) ---
export default function ObitoffzApp() {
  const [appState, setAppState] = useState('LOADING'); // LOADING, LOGIN, DASHBOARD
  const [authStatus, setAuthStatus] = useState('');

  // Simulação de Splash Screen com Branding
  useEffect(() => {
    const timer = setTimeout(() => {
      setAppState('LOGIN');
    }, 3000);
    return () => clearTimeout(timer);
  }, []);

  // Renderizador de Telas (Router)
  const renderScreen = () => {
    switch (appState) {
      case 'LOADING':
        return <LoadingScreen />;
      case 'LOGIN':
        return <LoginScreen onAuthenticated={() => setAppState('DASHBOARD')} />;
      case 'DASHBOARD':
        return <DashboardScreen />;
      default:
        return <LoginScreen onAuthenticated={() => setAppState('DASHBOARD')} />;
    }
  };

  return (
    <SafeAreaView style={{ flex: 1, backgroundColor: COLORS.background }}>
      {renderScreen()}
    </SafeAreaView>
  );
}

// --- 1. MÓDULO DE CARREGAMENTO (SPLASH) ---
const LoadingScreen = () => (
  <View style={styles.centered}>
    <Text style={styles.logoTextLarge}>obitoffz 🎀</Text>
    <ActivityIndicator size="large" color={COLORS.primary} />
    <Text style={styles.loadingText}>INICIALIZANDO SISTEMA...</Text>
  </View>
);

// --- 2. MÓDULO DE SEGURANÇA E LOGIN ---
const LoginScreen = ({ onAuthenticated }) => {
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);

  const handleLogin = () => {
    setLoading(true);
    // Simulação de processamento de segurança
    setTimeout(() => {
      if (password === 'chopper') {
        onAuthenticated();
      } else {
        alert('ACESSO NEGADO: SENHA INCORRETA');
        setLoading(false);
      }
    }, 1500);
  };

  return (
    <View style={styles.centered}>
      <Text style={styles.logoText}>obitoffz 🎀</Text>
      <Text style={styles.subtitle}>SISTEMA DE OTIMIZAÇÃO DE REDE</Text>

      <View style={styles.loginCard}>
        <TextInput
          style={styles.input}
          placeholder="SENHA DE ACESSO"
          placeholderTextColor={COLORS.textDim}
          secureTextEntry
          value={password}
          onChangeText={setPassword}
        />
        <TouchableOpacity 
          style={[styles.button, { opacity: loading ? 0.7 : 1 }]} 
          onPress={handleLogin}
          disabled={loading}
        >
          {loading ? (
            <ActivityIndicator color={COLORS.text} />
          ) : (
            <Text style={styles.buttonText}>AUTENTICAR</Text>
          )}
        </TouchableOpacity>
      </View>
    </View>
  );
};

// --- 3. MÓDULO DASHBOARD (FUNÇÕES E INJEÇÃO) ---
const DashboardScreen = () => {
  const [activeTab, setActiveTab] = useState('FUNÇÕES');
  const [modifiers, setModifiers] = useState({
    tracking: false,
    recoil: false,
    aimlock: false,
  });

  const toggleModifier = (key) => {
    setModifiers(prev => ({ ...prev, [key]: !prev[key] }));
  };

  const handleInjection = (game) => {
    alert(`[BYPASS] Iniciando chamada direta de pacote para ${game}...`);
  };

  return (
    <View style={{ flex: 1 }}>
      {/* Header de Navegação */}
      <View style={styles.navBar}>
        <TouchableOpacity onPress={() => setActiveTab('FUNÇÕES')}>
          <Text style={[styles.tabBtn, activeTab === 'FUNÇÕES' && styles.activeTab]}>FUNÇÕES</Text>
        </TouchableOpacity>
        <TouchableOpacity onPress={() => setActiveTab('INJEÇÃO')}>
          <Text style={[styles.tabBtn, activeTab === 'INJEÇÃO' && styles.activeTab]}>INJEÇÃO</Text>
        </TouchableOpacity>
      </View>

      <ScrollView contentContainerStyle={{ padding: 20 }}>
        {activeTab === 'FUNÇÕES' ? (
          <View>
            <Text style={styles.sectionTitle}>GERADOR DE DNS</Text>
            <View style={styles.row}>
              <TouchableOpacity style={styles.dnsBtn} onPress={() => alert(`Endpoint Android: ${DNS_DATA.ANDROID}`)}>
                <Text style={styles.btnTextSmall}>ANDROID</Text>
              </TouchableOpacity>
              <TouchableOpacity style={styles.dnsBtn} onPress={() => alert(`Endpoint iOS: ${DNS_DATA.IOS}`)}>
                <Text style={styles.btnTextSmall}>IOS</Text>
              </TouchableOpacity>
            </View>

            <Text style={styles.sectionTitle}>MODIFICADORES</Text>
            <View style={styles.card}>
              <Text style={styles.modifierText}>Ativar Rastreador (Tracking)</Text>
              <Switch value={modifiers.tracking} onValueChange={() => toggleModifier('tracking')} trackColor={{ true: COLORS.primary }} />
            </View>
            <View style={styles.card}>
              <Text style={styles.modifierText}>Anti Pinadeira (Recoil)</Text>
              <Switch value={modifiers.recoil} onValueChange={() => toggleModifier('recoil')} trackColor={{ true: COLORS.primary }} />
            </View>
            <View style={styles.card}>
              <Text style={styles.modifierText}>Aimlock (Smoothing)</Text>
              <Switch value={modifiers.aimlock} onValueChange={() => toggleModifier('aimlock')} trackColor={{ true: COLORS.primary }} />
            </View>
          </View>
        ) : (
          <View>
            <Text style={styles.sectionTitle}>LAUNCHER DE INJEÇÃO</Text>
            <Text style={styles.description}>Selecione o alvo para bypass de loja:</Text>
            
            <TouchableOpacity style={styles.injectBtn} onPress={() => handleInjection('FREEFIRE')}>
              <Text style={styles.btnText}>INJETAR FREEFIRE</Text>
            </TouchableOpacity>
            
            <TouchableOpacity style={[styles.injectBtn, { backgroundColor: '#333' }]} onPress={() => handleInjection('FREEFIRE MAX')}>
              <Text style={styles.btnText}>INJETAR FREEFIRE MAX</Text>
            </TouchableOpacity>
          </View>
        )}
      </ScrollView>
    </View>
  );
};

// --- ESTILIZAÇÃO (STYLESHEET) ---
const styles = StyleSheet.create({
  centered: { flex: 1, justifyContent: 'center', alignItems: 'center', padding: 20 },
  logoText: { fontSize: 32, fontWeight: 'bold', color: COLORS.primary, marginBottom: 5 },
  logoTextLarge: { fontSize: 38, fontWeight: 'bold', color: COLORS.primary, marginBottom: 20 },
  subtitle: { color: COLORS.textDim, fontSize: 14, marginBottom: 40, textAlign: 'center' },
  loadingText: { color: COLORS.secondary, marginTop: 20, letterSpacing: 2 },
  
  loginCard: { width: '100%', alignItems: 'center' },
  input: { width: '100%', backgroundColor: COLORS.surface, color: '#FFF', padding: 18, borderRadius: 12, marginBottom: 20, textAlign: 'center', fontSize: 16 },
  button: { backgroundColor: COLORS.primary, padding: 18, borderRadius: 12, width: '100%', alignItems: 'center' },
  buttonText: { color: '#FFF', fontWeight: 'bold', fontSize: 16 },

  navBar: { flexDirection: 'row', justifyContent: 'space-around', paddingVertical: 25, borderBottomWidth: 1, borderBottomColor: COLORS.surface },
  tabBtn: { color: COLORS.textDim, fontSize: 18, fontWeight: 'bold' },
  activeTab: { color: COLORS.primary },

  sectionTitle: { color: COLORS.secondary, fontSize: 20, fontWeight: 'bold', marginTop: 25, marginBottom: 15 },
  description: { color: COLORS.textDim, marginBottom: 20 },
  row: { flexDirection: 'row', justifyContent: 'space-between' },
  dnsBtn: { backgroundColor: COLORS.surface, padding: 15, borderRadius: 10, width: '48%', alignItems: 'center', borderWidth: 1, borderColor: COLORS.secondary },
  btnTextSmall: { color: '#FFF', fontWeight: 'bold' },
  
  card: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', backgroundColor: COLORS.surface, padding: 18, borderRadius: 15, marginBottom: 12 },
  modifierText: { color: '#FFF', fontSize: 16 },
  
  injectBtn: { backgroundColor: COLORS.primary, padding: 20, borderRadius: 15, alignItems: 'center', marginBottom: 15 },
  btnText: { color: '#FFF', fontWeight: 'bold', fontSize: 16 },
});