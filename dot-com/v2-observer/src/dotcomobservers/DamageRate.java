package dotcomobservers;

import dotcomgame.DotCom;

public class DamageRate implements Observer {
    private DotCom subject;

    public DamageRate(DotCom s){
        subject = s;
    }

    @Override
    public void update(){
        int org = subject.org_Size();
        int size = subject.get_Size();
        float damage = 100*((float)(org - size)/org);

        System.out.printf("Damage rate of %s : %.2f%%%n", subject.getName(), damage);
    }
}
