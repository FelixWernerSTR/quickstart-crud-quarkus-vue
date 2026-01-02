<template>
  <div class="panel">
    <div class="panel-header">
      <h2>Partnerliste</h2>
      <button class="btn btn-primary" @click="createNew">
        Neuer Partner
      </button>
    </div>

    <div class="table-wrapper" v-if="partnerDtoList && partnerDtoList.length">
      <table class="table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Vorname</th>
            <th>Geburtsdatum</th>
            <th>Straße</th>
            <th>Hausnr.</th>
            <th>PLZ</th>
            <th>Land</th>
            <th>Aktionen</th>
          </tr>
        </thead>
        <tbody>
          <tr
            v-for="(p, index) in partnerDtoList"
            :key="p.id ?? index"
          >
            <td>{{ p.id ?? '-' }}</td>
            <td>{{ p.name || '-' }}</td>
            <td>{{ p.vorname || '-' }}</td>
            <td>{{ p.geburtsDatum }}</td>
            <td>{{ p.strasse || '-' }}</td>
            <td>{{ p.hausNummer ?? '-' }}</td>
            <td>{{ p.plz ?? '-' }}</td>
            <td>{{ p.land || '-' }}</td>
            <td>
              <div class="btn-row">
                <button
                  class="btn btn-secondary"
                  @click="openDetails(p)"
                >
                  Details
                </button>
                <button
                  class="btn"
                  @click="openEdit(p)"
                >
                  Bearbeiten
                </button>
                <button
                  class="btn btn-danger"
                  @click="deletePartner(p)"
                >
                  Löschen
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>

      <p class="muted" style="margin-top: 0.5rem;">
        Gesamt: {{ partnerDtoList.length }} Partner.
      </p>
	  <p class="muted" style="margin-top: 0.5rem;">
	    Server RequestStatus: {{ requestState.requestStatus }}
	  </p>
    </div>

    <div v-else>
      <p class="muted">
        Keine Partner vorhanden. Lege mit „Neuer Partner“ einen Eintrag an.
      </p>
      <button class="btn btn-primary" @click="createNew">
        Neuer Partner
      </button>
    </div>
  </div>
</template>


<script lang="ts" src="./PartnerList.ts"></script>