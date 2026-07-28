
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '换模因素',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_4be9e370_ldit}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_4be9e370_78nd}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_4be9e370_qylc}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_4be9e370_ak2k}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momFactoryName.momFactoryName_MomFactoryName',
        name: "{{momFactoryName_MomFactoryName_MomFactoryName_c6c1da04_01oc}}",
        binding: 'momFactoryName.momFactoryName_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momFactoryName_MomFactoryName_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        name: "{{momWorkCenterName_MomWorkCenterName_MomWorkCenterName_112ce25c_4g0q}}",
        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
    })
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momChangeFactors',
        name: "{{momChangeFactors_bb05aa48_fy0z}}",
        binding: 'momChangeFactors',
        updateOn: 'blur',
        defaultI18nValue: '换模因素',
    })
    momChangeFactors: FormControl;

    @NgFormControl({
        id: 'momChangeTimes',
        name: "{{momChangeTimes_7be5baed_02u5}}",
        binding: 'momChangeTimes',
        updateOn: 'blur',
        defaultI18nValue: '换模时间',
    })
    momChangeTimes: FormControl;

    @NgFormControl({
        id: 'momLineManagemen.momLineManagemen_MomLineName',
        name: "{{momLineManagemen_MomLineManagemen_MomLineName_54627ba3_frbl}}",
        binding: 'momLineManagemen.momLineManagemen_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    momLineManagemen_MomLineManagemen_MomLineName: FormControl;

}