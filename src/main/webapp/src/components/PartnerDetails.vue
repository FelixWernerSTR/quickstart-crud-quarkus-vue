<template>
  <div class="panel">
    <div class="panel-header">
      <h2>Partnerdetails</h2>
      <span class="badge">
        {{ partnerDto.id ? 'ID: ' + partnerDto.id : 'Kein Partner ausgewählt' }}
      </span>
    </div>

    <div v-if="partnerDto && partnerDto.id != null">
      <div class="form-grid">
        <div class="form-field">
          <label>Name</label>
          <div>{{ partnerDto.name || '-' }}</div>
        </div>

        <div class="form-field">
          <label>Vorname</label>
          <div>{{ partnerDto.vorname || '-' }}</div>
        </div>

        <div class="form-field">
          <label>Geburtsdatum</label>
          <div>{{ partnerDto.geburtsDatum || '-' }}</div>
        </div>

        <div class="form-field">
          <label>Straße</label>
          <div>{{ partnerDto.strasse || '-' }}</div>
        </div>

        <div class="form-field">
          <label>Hausnummer</label>
          <div>{{ partnerDto.hausNummer ?? '-' }}</div>
        </div>

        <div class="form-field">
          <label>PLZ</label>
          <div>{{ partnerDto.plz ?? '-' }}</div>
        </div>

        <div class="form-field">
          <label>Land</label>
          <div>{{ partnerDto.land || '-' }}</div>
        </div>

        <div class="form-field" style="grid-column: 1 / -1;">
          <label>Beschreibung</label>
          <div>{{ partnerDto.description || '-' }}</div>
        </div>
      </div>

      <div class="btn-row">
        <button class="btn" @click="backToList">
          Zur Liste
        </button>
        <button class="btn btn-primary" @click="edit">
          Bearbeiten
        </button>
      </div>
    </div>

    <div v-else>
      <p class="muted">
        Kein Partner ausgewählt. Bitte wähle einen Eintrag in der Liste aus.
      </p>
      <button class="btn" @click="backToList">
        Zur Liste
      </button>
    </div>
  </div>
</template>

<script lang="ts" src="./PartnerDetails.ts"></script>