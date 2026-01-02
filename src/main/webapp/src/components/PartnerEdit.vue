<template>
  <div class="panel">
    <div class="panel-header">
      <h2>Partner bearbeiten</h2>
      <span class="badge badge-primary">
        {{ partnerDto.id ? 'ID: ' + partnerDto.id : 'Neuer Partner' }}
      </span>
    </div>

    <div class="form-grid">
      <div class="form-field">
        <label for="name">Name</label>
        <input
          id="name"
          type="text"
          v-model="partnerDto.name"
          placeholder="Name"
        />
      </div>

      <div class="form-field">
        <label for="vorname">Vorname</label>
        <input
          id="vorname"
          type="text"
          v-model="partnerDto.vorname"
          placeholder="Vorname"
        />
      </div>

      <div class="form-field">
        <label for="geburtsDatum">Geburtsdatum</label>
        <input
          id="geburtsDatum"
          type="date"
          v-model="partnerDto.geburtsDatum"
        />
      </div>

      <div class="form-field">
        <label for="strasse">Straße</label>
        <input
          id="strasse"
          type="text"
          v-model="partnerDto.strasse"
          placeholder="Straße"
        />
      </div>

      <div class="form-field">
        <label for="hausNummer">Hausnummer</label>
        <input
          id="hausNummer"
          type="number"
          v-model.number="partnerDto.hausNummer"
          placeholder="Nr."
        />
      </div>

      <div class="form-field">
        <label for="plz">PLZ</label>
        <input
          id="plz"
          type="number"
          v-model.number="partnerDto.plz"
          placeholder="PLZ"
        />
      </div>

      <div class="form-field">
        <label for="land">Land</label>
        <input
          id="land"
          type="text"
          v-model="partnerDto.land"
          placeholder="Land"
        />
      </div>

      <div class="form-field" style="grid-column: 1 / -1;">
        <label for="description">Beschreibung</label>
        <textarea
          id="description"
          rows="3"
          v-model="partnerDto.description"
          placeholder="Beschreibung"
        ></textarea>
      </div>
    </div>

    <div class="btn-row">
      <button class="btn btn-primary" @click="save">
        Speichern
      </button>
      <button class="btn btn-secondary" @click="reset">
        Zurücksetzen
      </button>
      <button class="btn" @click="backToList">
        Zur Liste
      </button>
    </div>

    <p class="muted" style="margin-top: 0.75rem;">
      Änderungen werden im PartnerStore gespeichert.
    </p>
	<p class="muted" style="margin-top: 0.5rem;">
	  Server RequestStatus: {{ requestState.requestStatus }}
	</p>
  </div>
</template>


<script lang="ts" src="./PartnerEdit.ts"></script>