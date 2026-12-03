<template>
    <div>
       <!-- <h2>{{ group_name }}</h2> -->
        <div>
            <div>
                <input placeholder="Search"/>
                <div>
                    <button>edit</button>
                    <button>Add</button>
                </div>
            </div>
            <!-->Todo components go here <-->
        </div>
    </div>
</template>

<script>
    export default {
        name:'TodoGroup',
    
        data() {
            return {
                search:'' 
            };
        } 

};
</script>

<style>


</style>