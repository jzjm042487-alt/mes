<template>
    <router-view v-slot="{ Component }">
        <transition :name="transitionName">
            <component :is="Component" />
        </transition>
    </router-view>
</template>

<script>
export default{
    data() {
        return {
        transitionName: '',
        };
    },
    watch: {
        $route(to, from) {
        if (to.query.FmRouterType === 'back') {
            this.transitionName = 'fm-slide-out';
        } else if (to.query.routeType === 'Forward') {
            this.transitionName = 'fm-slide-in';
        } else {
            this.transitionName = '';
        }
        },
    }
};
</script>